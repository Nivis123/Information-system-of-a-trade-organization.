package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}