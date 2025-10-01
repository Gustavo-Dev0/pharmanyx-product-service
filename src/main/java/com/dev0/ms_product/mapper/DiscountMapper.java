package com.dev0.ms_product.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.dev0.ms_product.dto.CreateDiscountDTO;
import com.dev0.ms_product.dto.DiscountDTO;
import com.dev0.ms_product.entity.Discount;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface DiscountMapper {

	DiscountDTO discountToDiscountDto(Discount discount);
	
	Discount discountDtoToDiscount(DiscountDTO discountDTO);
	
	Discount createDiscountDtoToDiscount( CreateDiscountDTO dto );
	
}
