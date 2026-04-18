package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.PriceChange;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PriceChangeRepository extends JpaRepository<PriceChange, Long> {
}