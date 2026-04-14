package io.petprojects.controller;

import io.petprojects.repository.ProductCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class CategoryController {

    private final ProductCategoryRepository repo;

    @GetMapping("/categories")
    public String list(Model model) {
        model.addAttribute("categories", repo.findAll());
        return "categories";
    }
}
