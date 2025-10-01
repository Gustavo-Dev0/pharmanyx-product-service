package com.dev0.ms_product.dto;

import lombok.Builder;

@Builder
public record ProductPresentationDTO (
		Long id,
		String description,
		Integer conversionFactor,
		String salePrice,
		Boolean status
	) {}