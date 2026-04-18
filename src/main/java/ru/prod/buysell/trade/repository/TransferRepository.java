package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
}