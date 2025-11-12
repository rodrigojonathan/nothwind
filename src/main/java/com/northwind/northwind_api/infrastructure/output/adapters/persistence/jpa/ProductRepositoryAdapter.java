package com.northwind.northwind_api.infrastructure.output.adapters.persistence.jpa;

import com.northwind.northwind_api.domain.model.Product;
import com.northwind.northwind_api.domain.ports.ProductRepositoryPort;
import com.northwind.northwind_api.infrastructure.mappers.ProductEntityMapper;
import org.springframework.stereotype.Component;


@Component
public class ProductRepositoryAdapter implements ProductRepositoryPort {

    private final JpaProductRepository jpa ;
    private final ProductEntityMapper mapper;


    public ProductRepositoryAdapter(JpaProductRepository jpa, ProductEntityMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public Product findById(Integer id) {
        return jpa.findById(id)
                .map(mapper::toDomain)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    @Override
    public Product save(Product product) {
     JpaProductoEntity entity = jpa.findById(product.getId())
             .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
     mapper.toEntity(product,entity);
     JpaProductoEntity saved = jpa.save(entity);
     return mapper.toDomain(saved);
    }
}
