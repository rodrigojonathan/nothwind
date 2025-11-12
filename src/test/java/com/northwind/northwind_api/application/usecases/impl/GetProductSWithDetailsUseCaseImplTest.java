package com.northwind.northwind_api.application.usecases.impl;

import com.northwind.northwind_api.infrastructure.input.web.dto.ProductViewDTO;
import com.northwind.northwind_api.infrastructure.output.adapters.persistence.jpa.JpaProductRepository;
import com.northwind.northwind_api.infrastructure.output.adapters.persistence.jpa.ProductWithDetailsProjection;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GetProductSWithDetailsUseCaseImplTest {

    @Test
    void shouldReturnMappedProductDetails() {
        JpaProductRepository repo = mock(JpaProductRepository.class);

        ProductWithDetailsProjection p = Mockito.mock(ProductWithDetailsProjection.class);
        when(p.getProductName()).thenReturn("Chai");
        when(p.getPrice()).thenReturn(18.0);
        when(p.getCategoryName()).thenReturn("Beverages");
        when(p.getCompanyName()).thenReturn("Exotic Liquids");

        when(repo.findProductsWithCategoryAndSupplier())
                .thenReturn(List.of(p));

        GetProductsWithDetailsUseCaseImpl useCase = new GetProductsWithDetailsUseCaseImpl(repo);

        List<ProductViewDTO> result = useCase.execute();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).productName()).isEqualTo("Chai");
        assertThat(result.get(0).price()).isEqualTo(18.0);
        assertThat(result.get(0).category()).isEqualTo("Beverages");
        assertThat(result.get(0).supplier()).isEqualTo("Exotic Liquids");

        verify(repo, times(1)).findProductsWithCategoryAndSupplier();

    }

    @Test
    void shouldReturnEmptyListWhenNoProductsFound() {
        JpaProductRepository repo = mock(JpaProductRepository.class);

        when(repo.findProductsWithCategoryAndSupplier())
                .thenReturn(List.of()); // lista vacía

        GetProductsWithDetailsUseCaseImpl useCase = new GetProductsWithDetailsUseCaseImpl(repo);

        List<ProductViewDTO> result = useCase.execute();

        assertNotNull(result);
        assertTrue(result.isEmpty(), "La lista debe estar vacía");
    }


}






