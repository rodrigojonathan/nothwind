package com.northwind.northwind_api.application.usecases.impl;

import com.northwind.northwind_api.domain.model.Product;
import com.northwind.northwind_api.domain.ports.ProductRepositoryPort;
import com.northwind.northwind_api.domain.service.ProductDomainService;

public class SellProductUseCase {

    private final ProductRepositoryPort repository;
    private final ProductDomainService domainService;

    public SellProductUseCase(ProductRepositoryPort repository, ProductDomainService domainService) {
        this.repository = repository;
        this.domainService = domainService;
    }

    public void execute ( Integer productId, int quantity){
        Product product = repository.findById(productId);
        domainService.vender(product, quantity);
        repository.save(product);
    }


}
