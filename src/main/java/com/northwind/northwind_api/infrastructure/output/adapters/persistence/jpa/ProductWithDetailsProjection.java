package com.northwind.northwind_api.infrastructure.output.adapters.persistence.jpa;

public interface ProductWithDetailsProjection {
    String getProductName();
    Double getPrice();
    String getCategoryName();
    String getCompanyName();

}
