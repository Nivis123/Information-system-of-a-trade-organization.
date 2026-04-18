package ru.prod.buysell.trade.controller;

import ru.prod.buysell.trade.service.ReportService;
import ru.prod.buysell.trade.repository.ProductRepository;
import ru.prod.buysell.trade.repository.SupplierRepository;
import ru.prod.buysell.trade.repository.TradePointRepository;
import ru.prod.buysell.trade.repository.PointTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/reports")
@RequiredArgsConstructor
public class ReportController {
    private final ReportService reportService;
    private final ProductRepository productRepository;
    private final SupplierRepository supplierRepository;
    private final TradePointRepository tradePointRepository;
    private final PointTypeRepository pointTypeRepository;

    @GetMapping
    public String menu() {
        return "reports/menu";
    }

    @GetMapping("/suppliers-by-product")
    public String suppliersByProduct(@RequestParam(required = false) Long productId,
                                     @RequestParam(required = false) Integer minQuantity,
                                     @RequestParam(required = false) String startDate,
                                     @RequestParam(required = false) String endDate,
                                     Model model) {
        model.addAttribute("products", productRepository.findAll());
        if (productId != null) {
            LocalDate start = startDate != null ? LocalDate.parse(startDate) : null;
            LocalDate end = endDate != null ? LocalDate.parse(endDate) : null;
            model.addAttribute("result", reportService.getSuppliersByProduct(productId, minQuantity, start, end));
        }
        return "reports/suppliers_by_product";
    }

    @GetMapping("/customers-by-product")
    public String customersByProduct(@RequestParam(required = false) Long productId,
                                     @RequestParam(required = false) Integer minQuantity,
                                     @RequestParam(required = false) String startDate,
                                     @RequestParam(required = false) String endDate,
                                     Model model) {
        model.addAttribute("products", productRepository.findAll());
        if (productId != null) {
            LocalDate start = startDate != null ? LocalDate.parse(startDate) : null;
            LocalDate end = endDate != null ? LocalDate.parse(endDate) : null;
            model.addAttribute("result", reportService.getCustomersByProduct(productId, minQuantity, start, end));
        }
        return "reports/customers_by_product";
    }

    @GetMapping("/stock-by-point")
    public String stockByPoint(@RequestParam(required = false) Long pointId, Model model) {
        model.addAttribute("points", tradePointRepository.findAll());
        if (pointId != null) {
            model.addAttribute("result", reportService.getStockByPoint(pointId));
        }
        return "reports/stock_by_point";
    }

    @GetMapping("/prices-by-product")
    public String pricesByProduct(@RequestParam(required = false) Long productId,
                                  @RequestParam(required = false) Long typeId,
                                  @RequestParam(required = false) Long pointId,
                                  Model model) {
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("types", pointTypeRepository.findAll());
        model.addAttribute("points", tradePointRepository.findAll());
        if (productId != null) {
            model.addAttribute("result", reportService.getPricesByProduct(productId, typeId, pointId));
        }
        return "reports/prices_by_product";
    }

    @GetMapping("/sales-per-seller")
    public String salesPerSeller(@RequestParam(required = false) String startDate,
                                 @RequestParam(required = false) String endDate,
                                 @RequestParam(required = false) Long typeId,
                                 @RequestParam(required = false) Long pointId,
                                 Model model) {
        model.addAttribute("types", pointTypeRepository.findAll());
        model.addAttribute("points", tradePointRepository.findAll());
        if (startDate != null && endDate != null) {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            model.addAttribute("result", reportService.getSalesPerSeller(start, end, typeId, pointId));
        }
        return "reports/sales_per_seller";
    }

    @GetMapping("/product-sales")
    public String productSales(@RequestParam(required = false) Long productId,
                               @RequestParam(required = false) String startDate,
                               @RequestParam(required = false) String endDate,
                               @RequestParam(required = false) Long typeId,
                               @RequestParam(required = false) Long pointId,
                               Model model) {
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("types", pointTypeRepository.findAll());
        model.addAttribute("points", tradePointRepository.findAll());
        if (productId != null && startDate != null && endDate != null) {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            model.addAttribute("result", reportService.getProductSales(productId, start, end, typeId, pointId));
        }
        return "reports/product_sales";
    }

    @GetMapping("/salaries")
    public String salaries(@RequestParam(required = false) Long typeId,
                           @RequestParam(required = false) Long pointId,
                           Model model) {
        model.addAttribute("types", pointTypeRepository.findAll());
        model.addAttribute("points", tradePointRepository.findAll());
        model.addAttribute("result", reportService.getSalaries(typeId, pointId));
        return "reports/salaries";
    }

    @GetMapping("/supplier-supplies")
    public String supplierSupplies(@RequestParam(required = false) Long supplierId,
                                   @RequestParam(required = false) Long productId,
                                   @RequestParam(required = false) String startDate,
                                   @RequestParam(required = false) String endDate,
                                   Model model) {
        model.addAttribute("suppliers", supplierRepository.findAll());
        model.addAttribute("products", productRepository.findAll());
        if (supplierId != null && productId != null) {
            LocalDate start = startDate != null ? LocalDate.parse(startDate) : null;
            LocalDate end = endDate != null ? LocalDate.parse(endDate) : null;
            model.addAttribute("result", reportService.getSupplierSupplies(supplierId, productId, start, end));
        }
        return "reports/supplier_supplies";
    }

    @GetMapping("/efficiency")
    public String efficiency(@RequestParam(required = false) String metric,
                             @RequestParam(required = false) Long typeId,
                             Model model) {
        model.addAttribute("types", pointTypeRepository.findAll());
        if (metric != null) {
            model.addAttribute("result", reportService.getEfficiency(metric, typeId));
        }
        return "reports/efficiency";
    }

    @GetMapping("/profitability")
    public String profitability(@RequestParam(required = false) Long pointId,
                                @RequestParam(required = false) String startDate,
                                @RequestParam(required = false) String endDate,
                                Model model) {
        model.addAttribute("points", tradePointRepository.findAll());
        if (pointId != null && startDate != null && endDate != null) {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            model.addAttribute("result", reportService.getProfitability(pointId, start, end));
        }
        return "reports/profitability";
    }

    @GetMapping("/order-supplies")
    public String orderSupplies(@RequestParam(required = false) Long orderId, Model model) {
        if (orderId != null) {
            model.addAttribute("result", reportService.getSuppliesByOrder(orderId));
        }
        return "reports/order_supplies";
    }

    @GetMapping("/customer-product")
    public String customerProduct(@RequestParam(required = false) Long productId,
                                  @RequestParam(required = false) String startDate,
                                  @RequestParam(required = false) String endDate,
                                  @RequestParam(required = false) Long typeId,
                                  @RequestParam(required = false) Long pointId,
                                  Model model) {
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("types", pointTypeRepository.findAll());
        model.addAttribute("points", tradePointRepository.findAll());
        if (productId != null) {
            LocalDate start = startDate != null ? LocalDate.parse(startDate) : null;
            LocalDate end = endDate != null ? LocalDate.parse(endDate) : null;
            model.addAttribute("result", reportService.getCustomersByProductDetailed(productId, start, end, typeId, pointId));
        }
        return "reports/customer_product";
    }

    @GetMapping("/active-customers")
    public String activeCustomers(@RequestParam(required = false) Long typeId,
                                  @RequestParam(required = false) Long pointId,
                                  Model model) {
        model.addAttribute("types", pointTypeRepository.findAll());
        model.addAttribute("points", tradePointRepository.findAll());
        model.addAttribute("result", reportService.getActiveCustomers(typeId, pointId));
        return "reports/active_customers";
    }

    @GetMapping("/turnover")
    public String turnover(@RequestParam(required = false) Long typeId,
                           @RequestParam(required = false) Long pointId,
                           @RequestParam(required = false) String startDate,
                           @RequestParam(required = false) String endDate,
                           Model model) {
        model.addAttribute("types", pointTypeRepository.findAll());
        model.addAttribute("points", tradePointRepository.findAll());
        if (startDate != null && endDate != null) {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            model.addAttribute("result", reportService.getTurnover(typeId, pointId, start, end));
        }
        return "reports/turnover";
    }
}