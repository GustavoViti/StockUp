package com.stockup.inventory.dto;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;

public class ProductDTO {

    public String name;
    public int quantity;

    public ProductDTO() {
    }
}
