package com.dev0.ms_product.dto;

import java.math.BigDecimal;

import lombok.Builder;

@Builder
public record ProductPresentationDTO (
		Long id,
		String description,
		String type,
		Integer conversionFactor,
		BigDecimal salePrice,
		Boolean allowsSale
	) {}