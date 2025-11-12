package com.northwind.northwind_api.domain.model;

public class Product {
    private Integer id;
    private String name;
    private Double price;
    private Integer stock;
    private boolean discontinued;

    public Product(Integer id, String name, Double price, Integer stock, boolean discontinued) {
        if (price < 0) throw new IllegalArgumentException("Precio inválido");
        if (stock < 0) throw new IllegalArgumentException("Stock inválido");
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.discontinued = discontinued;
    }

    public void reducirStock(int quantity) {
        this.stock -= quantity;
    }

    public boolean estaDisponible() {
        return stock > 0 && !discontinued;
    }



    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public boolean isDiscontinued() {
        return discontinued;
    }

    public void setDiscontinued(boolean discontinued) {
        this.discontinued = discontinued;
    }
}


