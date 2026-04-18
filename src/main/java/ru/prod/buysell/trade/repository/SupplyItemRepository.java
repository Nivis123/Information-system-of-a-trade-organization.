package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.SupplyItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplyItemRepository extends JpaRepository<SupplyItem, Long> {
}