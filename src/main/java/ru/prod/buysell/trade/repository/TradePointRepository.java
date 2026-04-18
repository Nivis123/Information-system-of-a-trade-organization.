package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.TradePoint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface TradePointRepository extends JpaRepository<TradePoint, Long>, JpaSpecificationExecutor<TradePoint> {
}