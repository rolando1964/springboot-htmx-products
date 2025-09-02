package com.example.products.service;

import com.example.products.model.Product;
import com.example.products.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;
    private final RestTemplate restTemplate = new RestTemplate();

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    // Se ejecuta al iniciar y cada 24h
    @Scheduled(initialDelay = 0, fixedRate = 86400000)
    public void fetchProducts() {
        String url = "https://famme.no/products.json";
        Product[] products = restTemplate.getForObject(url, Product[].class);
        if (products != null) {
            repo.deleteAll(); // Limitar a 50
            List<Product> limited = Arrays.stream(products).limit(50).toList();
            repo.saveAll(limited);
        }
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public Product save(Product p) {
        return repo.save(p);
    }
}
