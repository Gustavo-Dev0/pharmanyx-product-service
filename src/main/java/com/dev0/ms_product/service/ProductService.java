package com.dev0.ms_product.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.dev0.ms_product.dto.ProductCreateDTO;
import com.dev0.ms_product.dto.ProductDTO;

public interface ProductService {

	ProductDTO saveProduct(ProductCreateDTO dto);

	ProductDTO getProduct(Long id) throws Exception;

	ProductDTO updateProduct(ProductDTO dto, Long id) throws Exception;

	Page<ProductDTO> getAllProducts(int page, int size, String sortBy, String direction, String query);

	//List<ProductDTO> getProductsCloseToExpiration();
	
	Boolean existsById(Long id);

	List<ProductDTO> getProductsByName(String name);
	
}
