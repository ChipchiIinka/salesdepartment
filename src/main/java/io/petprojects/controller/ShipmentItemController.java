package io.petprojects.controller;

import io.petprojects.repository.ShipmentItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class ShipmentItemController {

    private final ShipmentItemRepository repo;

    @GetMapping("/shipment-items")
    public String list(Model model) {
        model.addAttribute("items", repo.findAll());
        return "shipment_items";
    }
}
