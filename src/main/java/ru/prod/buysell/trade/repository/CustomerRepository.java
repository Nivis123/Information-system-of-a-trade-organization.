package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}