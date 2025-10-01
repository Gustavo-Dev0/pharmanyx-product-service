package com.dev0.ms_product.exception;

public class ProductNotFoundException extends BusinessException {
	
    public ProductNotFoundException(Long id) {
        super("PRODUCT_NOT_FOUND", "Product with id " + id + " not found");
    }
    
}