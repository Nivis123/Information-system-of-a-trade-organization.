package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository extends JpaRepository<Sale, Long> {
}