package com.dev0.ms_product.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dev0.ms_product.dto.ProductCreateDTO;
import com.dev0.ms_product.dto.ProductDTO;
import com.dev0.ms_product.entity.Product;
import com.dev0.ms_product.exception.ProductNotFoundException;
import com.dev0.ms_product.mapper.ProductMapper;
import com.dev0.ms_product.repository.ProductRepository;
import com.dev0.ms_product.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	private final ProductRepository _productRepository;
	private final ProductMapper _productMapper;
	
	public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper) {
		this._productRepository = productRepository;
		this._productMapper = productMapper;
	}
	
	@Override
	public ProductDTO saveProduct(ProductCreateDTO dto) {
		Product productToSave = _productMapper.productCreateDTOToProduct(dto);
		Product productSaved = _productRepository.save(productToSave);
		
		return _productMapper.productToProductDTO(productSaved);
	}

	@Override
	public ProductDTO getProduct(Long id) throws Exception {
		
		return _productRepository.findById(id)
				.map(_productMapper::productToProductDTO)
				.orElseThrow(() -> new ProductNotFoundException(id));
	}

	@Override
	public ProductDTO updateProduct(ProductDTO dto, Long id) throws Exception {
		
		Product productToUpdate = _productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
		productToUpdate.setName(dto.name());

		Product productUpdated = _productRepository.save(productToUpdate);

		return _productMapper.productToProductDTO(productUpdated);
	}

	@Override
	public List<ProductDTO> getAllProducts() {

		return _productRepository.findAll().stream()
				.map(_productMapper::productToProductDTO)
				.toList();
	}

	/*@Override
	public List<ProductDTO> getProductsCloseToExpiration() {
		
		Calendar limitDate = Calendar.getInstance();
		limitDate.add(Calendar.MONTH, 3);//3 month of limit
		
		return _productRepository.findByExpirationDateLessThan(limitDate.getTime()).stream()
				.map(_productMapper::productToProductoDTO)
				.toList();
	}*/

	@Override
	public Boolean existsById(Long id) {
		
		return _productRepository.existsById(id);
	}

	@Override
	public List<ProductDTO> getProductsByName(String name) {
		return _productRepository.findByNameContainingIgnoreCase(name).stream()
				.map(_productMapper::productToProductDTO)
				.toList();
	}

	
}
