package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}