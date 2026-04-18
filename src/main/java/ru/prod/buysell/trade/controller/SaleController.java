package ru.prod.buysell.trade.controller;

import ru.prod.buysell.trade.model.entity.Sale;
import ru.prod.buysell.trade.service.SaleService;
import ru.prod.buysell.trade.repository.TradePointRepository;
import ru.prod.buysell.trade.repository.EmployeeRepository;
import ru.prod.buysell.trade.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/sales")
@RequiredArgsConstructor
public class SaleController {
    private final SaleService saleService;
    private final TradePointRepository tradePointRepository;
    private final EmployeeRepository employeeRepository;
    private final ProductRepository productRepository;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        model.addAttribute("sales", saleService.findAllSales(PageRequest.of(page, 10)));
        return "sales/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("sale", new Sale());
        model.addAttribute("points", tradePointRepository.findAll());
        model.addAttribute("employees", employeeRepository.findAll());
        model.addAttribute("products", productRepository.findAll());
        return "sales/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Sale sale) {
        saleService.saveSale(sale);
        return "redirect:/sales";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        saleService.deleteSale(id);
        return "redirect:/sales";
    }
}