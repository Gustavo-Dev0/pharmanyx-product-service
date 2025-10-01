package com.dev0.ms_product.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.Builder;

@Builder
public record ProductDTO (
		Long id,
		String code,
		String name,
		String laboratory,
		String sanitaryRegistration,
		BigDecimal purchasePrice,
		Boolean requiresPrescription,
		//String status,
		List<ProductPresentationDTO> presentations
		//LocalDateTime createdAt,
		//LocalDateTime updatedAt
	) {}