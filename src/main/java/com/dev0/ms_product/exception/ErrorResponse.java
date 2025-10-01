package com.dev0.ms_product.exception;

public record ErrorResponse(
		String errorCode,
		String message
){}
