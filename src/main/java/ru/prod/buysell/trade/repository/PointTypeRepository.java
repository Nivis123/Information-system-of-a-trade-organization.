package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.PointType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PointTypeRepository extends JpaRepository<PointType, Long> {
}