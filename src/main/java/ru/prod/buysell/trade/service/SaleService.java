package ru.prod.buysell.trade.service;

import ru.prod.buysell.trade.model.entity.Sale;
import ru.prod.buysell.trade.model.entity.SaleWithCustomer;
import ru.prod.buysell.trade.repository.SaleRepository;
import ru.prod.buysell.trade.repository.SaleWithCustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SaleService {
    private final SaleRepository saleRepository;
    private final SaleWithCustomerRepository saleWithCustomerRepository;

    public Page<Sale> findAllSales(Pageable pageable) {
        return saleRepository.findAll(pageable);
    }

    public Sale findSaleById(Long id) {
        return saleRepository.findById(id).orElse(null);
    }

    public Sale saveSale(Sale sale) {
        return saleRepository.save(sale);
    }

    public SaleWithCustomer saveSaleWithCustomer(SaleWithCustomer sale) {
        return saleWithCustomerRepository.save(sale);
    }

    public void deleteSale(Long id) {
        saleRepository.deleteById(id);
    }
}