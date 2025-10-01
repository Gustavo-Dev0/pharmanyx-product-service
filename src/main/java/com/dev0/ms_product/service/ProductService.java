package com.dev0.ms_product.service;

import java.util.List;

import com.dev0.ms_product.dto.ProductCreateDTO;
import com.dev0.ms_product.dto.ProductDTO;

public interface ProductService {

	ProductDTO saveProduct(ProductCreateDTO dto);

	ProductDTO getProduct(Long id) throws Exception;

	ProductDTO updateProduct(ProductDTO dto, Long id) throws Exception;

	List<ProductDTO> getAllProducts();

	//List<ProductDTO> getProductsCloseToExpiration();
	
	Boolean existsById(Long id);

	List<ProductDTO> getProductsByName(String name);
	
}
