package com.northwind.northwind_api.application.usecases.impl;

import com.northwind.northwind_api.application.usecases.GetProductsWithDetailsUseCase;
import com.northwind.northwind_api.infrastructure.input.web.dto.ProductViewDTO;
import com.northwind.northwind_api.infrastructure.output.adapters.persistence.jpa.JpaProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetProductsWithDetailsUseCaseImpl implements GetProductsWithDetailsUseCase {

    private final JpaProductRepository jpa;

    public GetProductsWithDetailsUseCaseImpl(JpaProductRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<ProductViewDTO> execute() {
        return jpa.findProductsWithCategoryAndSupplier()
                .stream()
                .map(p -> new ProductViewDTO(
                        p.getProductName(),
                        p.getPrice(),
                        p.getCategoryName(),
                        p.getCompanyName()
                ))
                .toList();
    }
}

