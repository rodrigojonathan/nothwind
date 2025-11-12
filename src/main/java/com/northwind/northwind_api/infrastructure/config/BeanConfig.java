package com.northwind.northwind_api.infrastructure.config;


import com.northwind.northwind_api.application.usecases.impl.SellProductUseCase;
import com.northwind.northwind_api.domain.ports.ProductRepositoryPort;
import com.northwind.northwind_api.domain.service.ProductDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public SellProductUseCase sellProductUseCase (ProductRepositoryPort repo, ProductDomainService service){
        return new SellProductUseCase(repo, service);
    }

    @Bean
    public ProductDomainService productDomainService(){
        return new ProductDomainService();
    }
}
