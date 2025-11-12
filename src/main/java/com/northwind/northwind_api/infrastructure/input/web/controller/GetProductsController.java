package com.northwind.northwind_api.infrastructure.input.web.controller;

import com.northwind.northwind_api.application.usecases.GetProductsWithDetailsUseCase;
import com.northwind.northwind_api.infrastructure.input.web.dto.ProductViewDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping ("api/v1/products")
public class GetProductsController {

    public final GetProductsWithDetailsUseCase useCase;

    public GetProductsController(GetProductsWithDetailsUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping ("/details")
    public List<ProductViewDTO> getDetails () {
        return useCase.execute();
    }
}
