package io.petprojects.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/reports")
public class ReportController {

    private final JdbcTemplate jdbc;

    public ReportController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping
    public String page() {
        return "reports";
    }

    @PostMapping
    public String runReport(@RequestParam String reportType, Model model) {

        String sql;

        if ("table".equals(reportType)) {
            sql = """
                SELECT
                    p.name AS Товар,
                    c.name AS Клиент,
                    s.shipment_date AS Дата_отгрузки,
                    si.sum AS Сумма_реализации,
                    pay.payment_date AS Дата_оплаты,
                    pay.amount AS Сумма_оплаты
                FROM SHIPMENT s
                JOIN CLIENT c ON s.client_id = c.client_id
                JOIN SHIPMENT_ITEM si ON s.shipment_id = si.shipment_id
                JOIN PRODUCT p ON p.product_id = si.product_id
                LEFT JOIN PAYMENT pay ON pay.shipment_id = s.shipment_id;
            """;
        } else {
            sql = """
                SELECT
                    p.name AS Товар,
                    p.price AS Цена,
                    pc.name AS Категория,
                    p.picture_path AS Изображение
                FROM PRODUCT p
                JOIN PRODUCT_CATEGORY pc
                    ON pc.category_id = p.category_id
                ORDER BY pc.name, p.name;
            """;
        }
        List<Map<String, Object>> rows = jdbc.queryForList(sql);
        model.addAttribute("rows", rows);
        if (!rows.isEmpty()) {
            System.out.println(rows);
            model.addAttribute("columns", rows.get(0).keySet());
        }
        return "report_result";
    }
}
