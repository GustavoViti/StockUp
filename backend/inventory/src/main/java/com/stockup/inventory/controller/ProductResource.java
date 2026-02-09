package com.stockup.inventory.controller;

import java.util.List;

import com.stockup.inventory.dto.ProductDTO;
import com.stockup.inventory.model.Product;
import com.stockup.inventory.service.ProductService;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/products")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ProductResource {

    @Inject
    ProductService service;

    @GET
    public List<Product> listAll() {
        return service.findAll();
    }

    @GET
    @Path("/{id}")
    public Product findById(@PathParam("id") Long id) {
        return service.findById(id);
    }

 @POST
public Product create(Product product) {
    return service.create(product);
}




    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.delete(id);
    }
}
