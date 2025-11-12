package com.northwind.northwind_api.application.usecases;

import com.northwind.northwind_api.infrastructure.input.web.dto.ProductViewDTO;
import com.northwind.northwind_api.infrastructure.output.adapters.persistence.jpa.ProductWithDetailsProjection;

import java.util.List;

public interface GetProductsWithDetailsUseCase {

    List<ProductViewDTO> execute();
}
