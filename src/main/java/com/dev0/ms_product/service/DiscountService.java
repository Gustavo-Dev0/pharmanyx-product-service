package com.dev0.ms_product.service;

import java.util.List;

import com.dev0.ms_product.dto.CreateDiscountDTO;
import com.dev0.ms_product.dto.DiscountDTO;

public interface DiscountService {

	DiscountDTO saveDiscount(CreateDiscountDTO dto);

	DiscountDTO getDiscount(Long id) throws Exception;

	DiscountDTO updateDiscount(DiscountDTO dto, Long id) throws Exception;

	List<DiscountDTO> getAllDiscounts();

	DiscountDTO getDiscountByProduct(Long productId);
	
}
