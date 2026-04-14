package io.petprojects.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/procedures")
@RequiredArgsConstructor
public class ProcedureController {

    private final JdbcTemplate jdbc;

    @GetMapping
    public String page() {
        return "procedures";
    }

    @PostMapping("/findProduct")
    public String findProduct(@RequestParam String name, Model model) {

        var rows = jdbc.queryForList("SELECT * FROM FindProductByName(?)", name);
        return buildResult(model, rows);
    }

    @PostMapping("/findClient")
    public String findClient(@RequestParam String name, Model model) {

        var rows = jdbc.queryForList("SELECT * FROM FindClient(?)", name);
        return buildResult(model, rows);
    }

    @PostMapping("/shipmentsByDate")
    public String shipmentsByDate(
            @RequestParam String from,
            @RequestParam String to,
            Model model
    ) {

        var rows = jdbc.queryForList(
                "SELECT * FROM GetShipmentsByDate(?::date, ?::date)",
                from, to
        );

        return buildResult(model, rows);
    }

    @PostMapping("/topProducts")
    public String topProducts(Model model) {

        var rows = jdbc.queryForList("SELECT * FROM GetTopProducts()");
        return buildResult(model, rows);
    }

    @PostMapping("/clientDebt")
    public String clientDebt(@RequestParam int clientId, Model model) {

        var rows = jdbc.queryForList(
                "SELECT * FROM GetClientDebt(?)",
                clientId
        );

        return buildResult(model, rows);
    }

    @PostMapping("/createShipment")
    public String createShipment(
            @RequestParam int clientId,
            @RequestParam String itemsJson
    ) {

        jdbc.update(
                "CALL CreateShipmentSimple(?::int, ?::jsonb)",
                clientId,
                itemsJson
        );

        return "redirect:/shipments";
    }

    @PostMapping("/makePayment")
    public String makePayment(
            @RequestParam int shipmentId,
            @RequestParam int clientId,
            @RequestParam BigDecimal amount
    ) {

        jdbc.update(
                "CALL MakePayment(?::int, ?::int, ?::numeric)",
                shipmentId,
                clientId,
                amount
        );

        return "redirect:/payments";
    }

    private String buildResult(Model model, List<Map<String, Object>> rows) {

        model.addAttribute("rows", rows);

        if (!rows.isEmpty()) {
            model.addAttribute("columns", new ArrayList<>(rows.get(0).keySet()));
        }

        return "procedure_result";
    }
}
