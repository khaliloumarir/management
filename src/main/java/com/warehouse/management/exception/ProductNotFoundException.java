package com.warehouse.management.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id){
        super("The Product with id '"+id+"' is not in our records");
    }
}
