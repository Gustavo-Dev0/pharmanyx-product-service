package com.dev0.ms_product.dto;

import lombok.Builder;

@Builder
public record ProductPresentationCreateDTO (
		String description,
		Integer conversionFactor,
		String salePrice,
		Boolean status
	) {}