package com.dev0.ms_product.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.dev0.ms_product.entity.Product;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class DiscountDTO {

	private Long id;
	
	private LocalDateTime startDateTime;
	
	private LocalDateTime endDateTime;
	
	private Double amount;
	
    private Double percentage;
    
    private String description;
    
    private List<Product> specificProducts;
    
    private Boolean isApplicableToAllProducts;
    
    private Double minimumPurchaseAmount;
    
    private Boolean isActive;
}
