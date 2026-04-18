package ru.prod.buysell.trade.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class ReportService {
    @PersistenceContext
    private EntityManager em;

    // 1. Поставщики по товару за период
    public List<Object[]> getSuppliersByProduct(Long productId, Integer minQuantity, LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT s.id, s.name, COALESCE(SUM(si.quantity), 0) as total " +
                "FROM supplier s " +
                "JOIN purchase_order po ON po.supplier_id = s.id " +
                "JOIN order_item oi ON oi.order_id = po.id " +
                "JOIN supply sup ON sup.order_id = po.id " +
                "JOIN supply_item si ON si.supply_id = sup.id AND si.product_id = oi.product_id " +
                "WHERE oi.product_id = ?1 " +
                "AND (?2 IS NULL OR sup.supply_date >= ?3) " +
                "AND (?4 IS NULL OR sup.supply_date <= ?5) " +
                "GROUP BY s.id, s.name " +
                "HAVING (?6 IS NULL OR SUM(si.quantity) >= ?6)";
        var query = em.createNativeQuery(sql);
        query.setParameter(1, productId);
        query.setParameter(2, startDate);
        query.setParameter(3, startDate);
        query.setParameter(4, endDate);
        query.setParameter(5, endDate);
        query.setParameter(6, minQuantity);
        return query.getResultList();
    }

    // 2. Покупатели по товару за период
    public List<Object[]> getCustomersByProduct(Long productId, Integer minQuantity, LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT c.id, c.full_name, COALESCE(SUM(swc.quantity), 0) as total " +
                "FROM customer c " +
                "JOIN sale_with_customer swc ON swc.customer_id = c.id " +
                "WHERE swc.product_id = ?1 " +
                "AND (?2 IS NULL OR swc.sale_date >= ?3) " +
                "AND (?4 IS NULL OR swc.sale_date <= ?5) " +
                "GROUP BY c.id, c.full_name " +
                "HAVING (?6 IS NULL OR SUM(swc.quantity) >= ?6)";
        var query = em.createNativeQuery(sql);
        query.setParameter(1, productId);
        query.setParameter(2, startDate);
        query.setParameter(3, startDate);
        query.setParameter(4, endDate);
        query.setParameter(5, endDate);
        query.setParameter(6, minQuantity);
        return query.getResultList();
    }

    // 3. Остатки в торговой точке
    public List<Object[]> getStockByPoint(Long pointId) {
        return em.createNativeQuery("SELECT p.name, st.quantity FROM stock st JOIN product p ON p.id = st.product_id WHERE st.trade_point_id = ?1")
                .setParameter(1, pointId).getResultList();
    }

    // 4. Цены на товар по точкам
    public List<Object[]> getPricesByProduct(Long productId, Long typeId, Long pointId) {
        String sql = "SELECT tp.name, si.price_per_unit, sup.supply_date " +
                "FROM supply_item si " +
                "JOIN supply sup ON sup.id = si.supply_id " +
                "JOIN trade_point tp ON tp.id = sup.trade_point_id " +
                "WHERE si.product_id = ?1 " +
                "AND (?2 IS NULL OR tp.type_id = ?2) " +
                "AND (?3 IS NULL OR tp.id = ?3) " +
                "ORDER BY sup.supply_date DESC";
        var query = em.createNativeQuery(sql);
        query.setParameter(1, productId);
        query.setParameter(2, typeId);
        query.setParameter(3, pointId);
        return query.getResultList();
    }

    // 5. Выработка на продавца за период
    public List<Object[]> getSalesPerSeller(LocalDate startDate, LocalDate endDate, Long typeId, Long pointId) {
        String sql = "SELECT e.id, e.full_name, tp.name, COALESCE(SUM(s.quantity * s.price_per_unit), 0) as amount " +
                "FROM employee e " +
                "JOIN trade_point tp ON tp.id = e.trade_point_id " +
                "JOIN sale s ON s.employee_id = e.id " +
                "WHERE s.sale_date BETWEEN ?1 AND ?2 " +
                "AND (?3 IS NULL OR tp.type_id = ?3) " +
                "AND (?4 IS NULL OR tp.id = ?4) " +
                "GROUP BY e.id, e.full_name, tp.name";
        var query = em.createNativeQuery(sql);
        query.setParameter(1, startDate);
        query.setParameter(2, endDate);
        query.setParameter(3, typeId);
        query.setParameter(4, pointId);
        return query.getResultList();
    }

    // 6. Объем продаж товара за период
    public List<Object[]> getProductSales(Long productId, LocalDate startDate, LocalDate endDate, Long typeId, Long pointId) {
        String sql = "SELECT tp.name, COALESCE(SUM(s.quantity), 0) as qty, COALESCE(SUM(s.quantity * s.price_per_unit), 0) as amount " +
                "FROM sale s " +
                "JOIN trade_point tp ON tp.id = s.trade_point_id " +
                "WHERE s.product_id = ?1 " +
                "AND s.sale_date BETWEEN ?2 AND ?3 " +
                "AND (?4 IS NULL OR tp.type_id = ?4) " +
                "AND (?5 IS NULL OR tp.id = ?5) " +
                "GROUP BY tp.name";
        var query = em.createNativeQuery(sql);
        query.setParameter(1, productId);
        query.setParameter(2, startDate);
        query.setParameter(3, endDate);
        query.setParameter(4, typeId);
        query.setParameter(5, pointId);
        return query.getResultList();
    }

    // 7. Зарплата продавцов
    public List<Object[]> getSalaries(Long typeId, Long pointId) {
        String sql = "SELECT e.id, e.full_name, e.salary, tp.name " +
                "FROM employee e " +
                "JOIN trade_point tp ON tp.id = e.trade_point_id " +
                "WHERE (cast(?1 as bigint) IS NULL OR tp.type_id = ?1) " +
                "AND (cast(?2 as bigint) IS NULL OR tp.id = ?2)";

        Query query = em.createNativeQuery(sql);
        query.setParameter(1, typeId);
        query.setParameter(2, pointId);

        return query.getResultList();
    }

    // 8. Поставки товара поставщиком за период
    public List<Object[]> getSupplierSupplies(Long supplierId, Long productId, LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT sup.supply_date, tp.name, si.quantity, si.price_per_unit " +
                "FROM supply_item si " +
                "JOIN supply sup ON sup.id = si.supply_id " +
                "JOIN purchase_order po ON po.id = sup.order_id " +
                "JOIN trade_point tp ON tp.id = sup.trade_point_id " +
                "WHERE po.supplier_id = ?1 AND si.product_id = ?2 " +
                "AND (?3 IS NULL OR sup.supply_date >= ?3) " +
                "AND (?4 IS NULL OR sup.supply_date <= ?4)";
        var query = em.createNativeQuery(sql);
        query.setParameter(1, supplierId);
        query.setParameter(2, productId);
        query.setParameter(3, startDate);
        query.setParameter(4, endDate);
        return query.getResultList();
    }

    // 9. Эффективность (отношение продаж к площади/залам/прилавкам)
    public List<Object[]> getEfficiency(String metric, Long typeId) {
        String metricField;
        switch (metric) {
            case "size": metricField = "tp.size_sqm"; break;
            case "halls": metricField = "tp.num_halls"; break;
            default: metricField = "tp.num_counters";
        }
        String sql = "SELECT tp.name, COALESCE(SUM(s.quantity * s.price_per_unit), 0) / NULLIF(" + metricField + ", 0) as efficiency " +
                "FROM sale s JOIN trade_point tp ON tp.id = s.trade_point_id " +
                "WHERE (?1 IS NULL OR tp.type_id = ?1) " +
                "GROUP BY tp.id, tp.name";
        var query = em.createNativeQuery(sql);
        query.setParameter(1, typeId);
        return query.getResultList();
    }

    // 10. Рентабельность
    public List<Object[]> getProfitability(Long pointId, LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT tp.name, " +
                "COALESCE(SUM(s.quantity * s.price_per_unit), 0) as revenue, " +
                "COALESCE(SUM(e.salary), 0) + tp.rent_payment + tp.utilities_payment as costs " +
                "FROM trade_point tp " +
                "LEFT JOIN employee e ON e.trade_point_id = tp.id " +
                "LEFT JOIN sale s ON s.trade_point_id = tp.id " +
                "AND s.sale_date BETWEEN ?1 AND ?2 " +
                "WHERE tp.id = ?3 " +
                "GROUP BY tp.id, tp.name, tp.rent_payment, tp.utilities_payment";
        var query = em.createNativeQuery(sql);
        query.setParameter(1, startDate);
        query.setParameter(2, endDate);
        query.setParameter(3, pointId);
        return query.getResultList();
    }

    // 11. Поставки по заказу
    public List<Object[]> getSuppliesByOrder(Long orderId) {
        return em.createNativeQuery("SELECT p.name, si.quantity, si.price_per_unit, sup.supply_date " +
                        "FROM supply_item si JOIN supply sup ON sup.id = si.supply_id " +
                        "JOIN product p ON p.id = si.product_id WHERE sup.order_id = ?1")
                .setParameter(1, orderId).getResultList();
    }

    // 12. Покупатели указанного товара
    public List<Object[]> getCustomersByProductDetailed(Long productId, LocalDate startDate, LocalDate endDate, Long typeId, Long pointId) {
        String sql = "SELECT c.full_name, c.phone, COALESCE(SUM(swc.quantity), 0) as qty, COALESCE(SUM(swc.quantity * swc.price_per_unit), 0) as amount " +
                "FROM customer c JOIN sale_with_customer swc ON swc.customer_id = c.id " +
                "JOIN trade_point tp ON tp.id = swc.trade_point_id " +
                "WHERE swc.product_id = ?1 " +
                "AND (?2 IS NULL OR swc.sale_date >= ?2) " +
                "AND (?3 IS NULL OR swc.sale_date <= ?3) " +
                "AND (?4 IS NULL OR tp.type_id = ?4) " +
                "AND (?5 IS NULL OR tp.id = ?5) " +
                "GROUP BY c.id, c.full_name, c.phone";
        var query = em.createNativeQuery(sql);
        query.setParameter(1, productId);
        query.setParameter(2, startDate);
        query.setParameter(3, endDate);
        query.setParameter(4, typeId);
        query.setParameter(5, pointId);
        return query.getResultList();
    }

    // 13. Активные покупатели
    public List<Object[]> getActiveCustomers(Long typeId, Long pointId) {
        String sql = "SELECT c.full_name, COUNT(swc.id) as purchases, " +
                "COALESCE(SUM(s.quantity * s.price_per_unit), 0) as total " +
                "FROM customer c " +
                "JOIN sale_with_customer swc ON swc.customer_id = c.id " +
                "JOIN sale s ON s.id = swc.id " +
                "JOIN trade_point tp ON tp.id = s.trade_point_id " +
                "WHERE (CAST(?1 AS bigint) IS NULL OR tp.type_id = ?1) " +
                "AND (CAST(?2 AS bigint) IS NULL OR tp.id = ?2) " +
                "GROUP BY c.id, c.full_name " +
                "ORDER BY total DESC";

        Query query = em.createNativeQuery(sql);
        query.setParameter(1, typeId);
        query.setParameter(2, pointId);
        return query.getResultList();
    }

    // 14. Товарооборот
    public List<Object[]> getTurnover(Long typeId, Long pointId, LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT tp.name, COALESCE(SUM(s.quantity * s.price_per_unit), 0) as turnover " +
                "FROM sale s JOIN trade_point tp ON tp.id = s.trade_point_id " +
                "WHERE s.sale_date BETWEEN ?1 AND ?2 " +
                "AND (?3 IS NULL OR tp.type_id = ?3) " +
                "AND (?4 IS NULL OR tp.id = ?4) " +
                "GROUP BY tp.id, tp.name";
        var query = em.createNativeQuery(sql);
        query.setParameter(1, startDate);
        query.setParameter(2, endDate);
        query.setParameter(3, typeId);
        query.setParameter(4, pointId);
        return query.getResultList();
    }
}