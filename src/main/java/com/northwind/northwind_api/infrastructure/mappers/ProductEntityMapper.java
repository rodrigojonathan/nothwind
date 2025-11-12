package com.northwind.northwind_api.infrastructure.mappers;


import com.northwind.northwind_api.domain.model.Product;
import com.northwind.northwind_api.infrastructure.output.adapters.persistence.jpa.JpaProductoEntity;
import org.springframework.stereotype.Component;

@Component
public  class  ProductEntityMapper {


    public Product toDomain(JpaProductoEntity entity){
        return new Product(
                entity.getId(),
                entity.getName(),
                entity.getPrice(),
                entity.getStock(),
                entity.getDiscontinued() == 1
        );
    }

    public JpaProductoEntity toEntity(Product product, JpaProductoEntity entity){
         entity.setName(product.getName());
         entity.setPrice(product.getPrice());
         entity.setStock(product.getStock());
         entity.setDiscontinued(product.isDiscontinued() ? 1 : 0);
         return entity;
    }

}
