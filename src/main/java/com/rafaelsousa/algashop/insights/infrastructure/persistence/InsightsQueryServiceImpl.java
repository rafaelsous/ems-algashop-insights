package com.rafaelsousa.algashop.insights.infrastructure.persistence;

import com.rafaelsousa.algashop.insights.application.insights.InsightsQueryService;
import com.rafaelsousa.algashop.insights.application.insights.TopSellingProductOutput;

import lombok.RequiredArgsConstructor;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InsightsQueryServiceImpl implements InsightsQueryService {
    private static final String TOP_SELLING_PRODUCTS_SQL =
            """
            SELECT p.id                 AS product_id,
                   p.name               AS product_name,
                   p.category_name      AS category_name,
                   SUM(oi.quantity)     AS quantity,
                   SUM(oi.total_amount) AS revenue
            FROM order_item oi
                     INNER JOIN "order" o ON o.id = oi.order_id
                     INNER JOIN product p ON p.id = oi.product_id
            WHERE o.paid_at >= CAST(:startDate AS date)
              AND o.paid_at < CAST(:endDateExclusive AS date)
              AND o.canceled_at IS NULL
            GROUP BY p.id, p.name, p.category_name
            ORDER BY quantity DESC, revenue DESC, product_name
            LIMIT 15
            """;

    private final NamedParameterJdbcTemplate jdbcTemplate;

    @Override
    public List<TopSellingProductOutput> getTopSellingProducts(YearMonth yearMonth) {
        return jdbcTemplate.query(
                TOP_SELLING_PRODUCTS_SQL,
                Map.of(
                        "startDate", yearMonth.atDay(1),
                        "endDateExclusive", yearMonth.plusMonths(1).atDay(1)),
                (rs, _) ->
                        new TopSellingProductOutput(
                                rs.getObject("product_id", UUID.class),
                                rs.getString("product_name"),
                                rs.getString("category_name"),
                                rs.getLong("quantity"),
                                rs.getBigDecimal("revenue")));
    }
}
