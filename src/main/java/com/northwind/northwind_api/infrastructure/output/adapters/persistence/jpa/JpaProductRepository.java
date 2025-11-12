package com.northwind.northwind_api.infrastructure.output.adapters.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaProductRepository  extends JpaRepository<JpaProductoEntity, Integer> {

    @Query(value = """
        SELECT 
            p.product_name AS productName,
            p.unit_price AS price,
            c.category_name AS categoryName,
            s.company_name AS companyName
        FROM products p
        JOIN categories c ON p.category_id = c.category_id
        JOIN suppliers s ON p.supplier_id = s.supplier_id
        """, nativeQuery = true)
    List<ProductWithDetailsProjection> findProductsWithCategoryAndSupplier();


}
