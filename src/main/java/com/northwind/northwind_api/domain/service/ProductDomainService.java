package com.northwind.northwind_api.domain.service;

import com.northwind.northwind_api.domain.model.Product;

public class ProductDomainService {

    public void vender (Product product , int quantity){
        if (!product.estaDisponible()) throw  new IllegalStateException("Producto no esta disponible");
        if (quantity > product.getStock())throw new IllegalStateException("Stock insuficiente");
        if (quantity > product.getStock())throw new IllegalStateException("Stock insuficiente");
        product.reducirStock(quantity);
    }
}
