package com.dev0.ms_product.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "discounts")
public class Discount {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private LocalDateTime startDateTime;
	private LocalDateTime endDateTime;
	private Double amount;
    private Double percentage;
    private String description;
    
    @ManyToMany
    @JoinTable(
      name = "discount_products", 
      joinColumns = @JoinColumn(name = "discount_id"), 
      inverseJoinColumns = @JoinColumn(name = "product_id"))
    private List<Product> specificProducts;
    
    private Boolean isApplicableToAllProducts;
    private Double minimumPurchaseAmount;
    private Boolean isActive;
    
}
