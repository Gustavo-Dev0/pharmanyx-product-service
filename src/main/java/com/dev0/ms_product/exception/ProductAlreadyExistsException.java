package com.dev0.ms_product.exception;

public class ProductAlreadyExistsException extends BusinessException {
	
	public ProductAlreadyExistsException(String name) {
		super("PRODUCT_ALREADY_EXISTS", "Product with name '" + name + "' already exists");
	}

}
