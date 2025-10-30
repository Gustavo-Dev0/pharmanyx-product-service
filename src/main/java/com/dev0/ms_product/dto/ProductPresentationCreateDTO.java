package com.dev0.ms_product.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record ProductPresentationCreateDTO (
		String description,
		@NotBlank(message = "El tipo no puede estar vacío")
		String type,
		Integer conversionFactor,
		String salePrice,
		Boolean allowsSale
	) {}