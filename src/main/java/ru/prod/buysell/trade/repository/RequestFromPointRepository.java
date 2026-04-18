package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.RequestFromPoint;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequestFromPointRepository extends JpaRepository<RequestFromPoint, Long> {
}