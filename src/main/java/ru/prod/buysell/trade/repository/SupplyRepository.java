package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.Supply;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplyRepository extends JpaRepository<Supply, Long> {
}