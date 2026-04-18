package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository extends JpaRepository<Stock, Long> {
}