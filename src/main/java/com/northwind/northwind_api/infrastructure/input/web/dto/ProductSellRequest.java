package com.northwind.northwind_api.infrastructure.input.web.dto;

public record ProductSellRequest (
       Integer productId,
       Integer quantity
) {}
