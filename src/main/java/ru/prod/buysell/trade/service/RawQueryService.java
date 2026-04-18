package ru.prod.buysell.trade.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

@Service
public class RawQueryService {

    private final JdbcTemplate jdbcTemplate;

    public RawQueryService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional(readOnly = true)
    public List<Map<String, Object>> executeQuery(String sql) {
        String trimmed = sql.trim().toLowerCase();
        if (!trimmed.startsWith("select")) {
            throw new IllegalArgumentException("Разрешены только SELECT запросы");
        }
        return jdbcTemplate.queryForList(sql);
    }
}