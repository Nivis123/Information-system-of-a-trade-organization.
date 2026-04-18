package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.Hall;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HallRepository extends JpaRepository<Hall, Long> {
}