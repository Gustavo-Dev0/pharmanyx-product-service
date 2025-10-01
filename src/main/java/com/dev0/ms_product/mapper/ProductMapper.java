package com.dev0.ms_product.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.factory.Mappers;

import com.dev0.ms_product.dto.ProductCreateDTO;
import com.dev0.ms_product.dto.ProductDTO;
import com.dev0.ms_product.entity.Product;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {

	ProductDTO productToProductDTO(Product product);
	
	Product productDTOToProduct(ProductDTO productDTO);
	
	Product productCreateDTOToProduct( ProductCreateDTO dto );
	
}
