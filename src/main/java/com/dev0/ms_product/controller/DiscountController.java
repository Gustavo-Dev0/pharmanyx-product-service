package com.dev0.ms_product.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dev0.ms_product.dto.CreateDiscountDTO;
import com.dev0.ms_product.dto.DiscountDTO;
import com.dev0.ms_product.service.DiscountService;

@RestController
@RequestMapping("/discounts")
public class DiscountController {
	
	private final DiscountService _service;
	
	public DiscountController( DiscountService service )  {
		this._service = service;
	}

	@GetMapping(path = "/{productId}")
	public DiscountDTO getByProduct( Long productId ) {
		
		return _service.getDiscountByProduct(productId);
	} 
	
	@PostMapping
	public DiscountDTO save(@RequestBody CreateDiscountDTO dto ) {

		return _service.saveDiscount(dto);
	}
	
}
