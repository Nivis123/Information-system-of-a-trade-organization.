package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.SaleWithCustomer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleWithCustomerRepository extends JpaRepository<SaleWithCustomer, Long> {
}