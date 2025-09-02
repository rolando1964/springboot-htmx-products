package com.example.products.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Type;
import java.util.Map;

@Entity
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String sku;
    private Double price;

    @Type(org.hibernate.type.JsonType.class)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> details;
}
