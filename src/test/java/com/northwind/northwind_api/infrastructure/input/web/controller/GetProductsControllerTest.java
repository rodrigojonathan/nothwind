package com.northwind.northwind_api.infrastructure.input.web.controller;

import com.northwind.northwind_api.application.usecases.GetProductsWithDetailsUseCase;
import com.northwind.northwind_api.infrastructure.input.web.dto.ProductViewDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;


import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.hamcrest.Matchers.is;


@WebMvcTest(GetProductsController.class)
class GetProductsControllerTest {


    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GetProductsWithDetailsUseCase useCase;

    @Test
    void shouldReturnProductsAsJson() throws  Exception {
        List<ProductViewDTO> mockList = List.of(
          new ProductViewDTO("Chai", 18.0, "Beverages", "Exotic Liquids")
        );

        when(useCase.execute()).thenReturn(mockList);


        mockMvc.perform(get("/api/v1/products/details"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].productName").value("Chai"))
                .andExpect(jsonPath("$[0].price").value(18.0))
                .andExpect(jsonPath("$[0].category").value("Beverages"))
                .andExpect(jsonPath("$[0].supplier").value("Exotic Liquids"));
    }

}