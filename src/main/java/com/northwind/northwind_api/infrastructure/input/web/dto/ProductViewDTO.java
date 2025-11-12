package com.northwind.northwind_api.infrastructure.input.web.dto;

public record ProductViewDTO (
        String productName,
        Double price,
        String category,
        String supplier
){}
