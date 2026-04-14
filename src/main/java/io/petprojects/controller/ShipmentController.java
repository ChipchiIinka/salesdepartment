package io.petprojects.controller;

import io.petprojects.repository.ShipmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class ShipmentController {

    private final ShipmentRepository repo;

    @GetMapping("/shipments")
    public String list(Model model) {
        model.addAttribute("shipments", repo.findAll());
        return "shipments";
    }
}
