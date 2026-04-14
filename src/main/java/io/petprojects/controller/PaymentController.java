package io.petprojects.controller;

import io.petprojects.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentRepository repo;

    @GetMapping("/payments")
    public String list(Model model) {
        model.addAttribute("payments", repo.findAll());
        return "payments";
    }
}
