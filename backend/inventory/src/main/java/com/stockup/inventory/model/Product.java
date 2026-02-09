package com.stockup.inventory.model;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int quantity;

    // 🔹 Construtor vazio (OBRIGATÓRIO pro JPA)
    public Product() {
    }

    // 🔹 Construtor opcional
    public Product(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    // 🔹 Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {   // ⚠ atenção no N maiúsculo
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
