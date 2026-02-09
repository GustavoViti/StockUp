package com.stockup.inventory.repository;

import com.stockup.inventory.model.Product;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProductRepository implements PanacheRepository<Product> {
    // Panache já fornece: findAll, findById, persist, delete, etc.
}
