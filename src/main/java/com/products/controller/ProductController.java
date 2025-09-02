package com.example.products.controller;

import com.example.products.model.Product;
import com.example.products.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/products")
    public String listProducts(Model model) {
        model.addAttribute("products", service.getAll());
        return "fragments/table :: table-rows";
    }

    @PostMapping("/products")
    public String addProduct(@ModelAttribute Product product, Model model) {
        service.save(product);
        model.addAttribute("products", service.getAll());
        return "fragments/table :: table-rows";
    }
}
