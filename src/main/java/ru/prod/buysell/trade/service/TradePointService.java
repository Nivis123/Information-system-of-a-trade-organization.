package ru.prod.buysell.trade.service;

import ru.prod.buysell.trade.model.entity.TradePoint;
import ru.prod.buysell.trade.repository.TradePointRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TradePointService {
    private final TradePointRepository tradePointRepository;

    public Page<TradePoint> findAll(Pageable pageable) {
        return tradePointRepository.findAll(pageable);
    }

    public TradePoint findById(Long id) {
        return tradePointRepository.findById(id).orElse(null);
    }

    public TradePoint save(TradePoint tradePoint) {
        return tradePointRepository.save(tradePoint);
    }

    public void delete(Long id) {
        tradePointRepository.deleteById(id);
    }
}