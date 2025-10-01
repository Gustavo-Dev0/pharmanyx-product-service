package com.dev0.ms_product.dto;

import java.math.BigDecimal;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;


@Builder
public record ProductCreateDTO(
		@NotBlank(message = "El código no puede estar vacío")
		String code,
		@NotBlank(message = "El nombre no puede estar vacío")
		String name,
		@NotBlank(message = "El laboratorio no puede estar vacío")
		String laboratory,
		@NotBlank(message = "El registro sanitario no puede estar vacío")
		String sanitaryRegistration,
		@NotNull(message = "El precio de compra no puede estar vacío")
		BigDecimal purchasePrice,
		@NotNull(message = "El campo de prescripción es obligatorio")
		Boolean requiresPrescription,
		String status,
		List<ProductPresentationCreateDTO> presentations
) {}
