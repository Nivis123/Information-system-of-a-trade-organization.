package ru.prod.buysell.trade.controller;

import ru.prod.buysell.trade.model.entity.TradePoint;
import ru.prod.buysell.trade.service.TradePointService;
import ru.prod.buysell.trade.repository.PointTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/trade-points")
@RequiredArgsConstructor
public class TradePointController {
    private final TradePointService tradePointService;
    private final PointTypeRepository pointTypeRepository;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        model.addAttribute("points", tradePointService.findAll(PageRequest.of(page, 10)));
        return "trade_points/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("point", new TradePoint());
        model.addAttribute("types", pointTypeRepository.findAll());
        return "trade_points/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("point", tradePointService.findById(id));
        model.addAttribute("types", pointTypeRepository.findAll());
        return "trade_points/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute TradePoint point) {
        tradePointService.save(point);
        return "redirect:/trade-points";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        tradePointService.delete(id);
        return "redirect:/trade-points";
    }
}