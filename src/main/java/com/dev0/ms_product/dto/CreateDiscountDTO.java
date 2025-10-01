package com.dev0.ms_product.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateDiscountDTO {

	private LocalDateTime startDateTime;
	
	private LocalDateTime endDateTime;
	
	private Double amount;
	
    private Double percentage;
    
    private String description;
    
    private List<Long> specificProductIds;
    
    private Boolean isApplicableToAllProducts;
    
    private Double minimumPurchaseAmount;
    
    private Boolean isActive;
}
