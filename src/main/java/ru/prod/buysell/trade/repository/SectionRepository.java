package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.Section;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SectionRepository extends JpaRepository<Section, Long> {
}