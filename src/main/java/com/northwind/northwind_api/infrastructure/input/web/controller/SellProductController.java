package com.northwind.northwind_api.infrastructure.input.web.controller;


import com.northwind.northwind_api.application.usecases.impl.SellProductUseCase;
import com.northwind.northwind_api.infrastructure.input.web.dto.ProductSellRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/products")
public class SellProductController {

    private final SellProductUseCase sellProductUseCase;

    public SellProductController(SellProductUseCase sellProductUseCase) {
        this.sellProductUseCase = sellProductUseCase;
    }

    @PostMapping("/sell")
    public void sell (@RequestBody ProductSellRequest request){
        sellProductUseCase.execute(request.productId(),request.quantity());
    }
}
