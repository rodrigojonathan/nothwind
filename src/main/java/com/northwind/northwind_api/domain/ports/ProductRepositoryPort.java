package com.northwind.northwind_api.domain.ports;

import com.northwind.northwind_api.domain.model.Product;

public interface ProductRepositoryPort {

 Product findById(Integer id);

 Product save (Product product);
}
