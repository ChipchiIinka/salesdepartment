package io.petprojects.controller;

import io.petprojects.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class ClientController {

    private final ClientRepository repo;

    @GetMapping("/clients")
    public String list(Model model) {
        model.addAttribute("clients", repo.findAll());
        return "clients";
    }
}
