package ru.prod.buysell.trade.controller;

import ru.prod.buysell.trade.service.RawQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/raw-query")
@RequiredArgsConstructor
public class RawQueryController {
    private final RawQueryService rawQueryService;

    @GetMapping
    public String form() {
        return "raw_query";
    }

    @PostMapping
    public String execute(@RequestParam String sql, Model model) {
        try {
            List<Map<String, Object>> rows = rawQueryService.executeQuery(sql);
            if (!rows.isEmpty()) {
                List<String> columnNames = new ArrayList<>(rows.get(0).keySet());
                model.addAttribute("columnNames", columnNames);
                model.addAttribute("rows", rows);
            } else {
                model.addAttribute("rows", rows);
            }
            model.addAttribute("sql", sql);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("sql", sql);
        }
        return "raw_query";
    }
}