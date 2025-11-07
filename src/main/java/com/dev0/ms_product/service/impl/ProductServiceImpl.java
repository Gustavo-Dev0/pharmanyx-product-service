package com.dev0.ms_product.service.impl;

import java.util.List;

import com.dev0.ms_product.repository.specification.ProductSpecifications;
import org.slf4j.Logger;

import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.dev0.ms_product.dto.ProductCreateDTO;
import com.dev0.ms_product.dto.ProductDTO;
import com.dev0.ms_product.entity.Product;
import com.dev0.ms_product.exception.ProductAlreadyExistsException;
import com.dev0.ms_product.exception.ProductNotFoundException;
import com.dev0.ms_product.mapper.ProductMapper;
import com.dev0.ms_product.repository.ProductRepository;
import com.dev0.ms_product.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
	
	private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

	private final ProductRepository _productRepository;
	private final ProductMapper _productMapper;
	
	public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper) {
		this._productRepository = productRepository;
		this._productMapper = productMapper;
	}
	
	@Override
	public ProductDTO saveProduct(ProductCreateDTO dto) {
		
		if (dto == null) {
		    throw new IllegalArgumentException("ProductCreateDTO no puede ser nulo");
		}
		
		log.info("Iniciando guardado de producto: {}", dto.code());
		log.info("Detalles del producto a guardar: {}", dto.presentations().toString());
		
		Product productToSave = _productMapper.productCreateDTOToProduct(dto);
		
		try {
			if (productExists(productToSave)) {
	            log.warn("Intento de guardar producto duplicado: {}", dto.code());
	            throw new ProductAlreadyExistsException(dto.code());
	        }
			
			productToSave.getPresentations().forEach(presentation -> {
				presentation.setProduct(productToSave);
			});
			
			Product productSaved = _productRepository.save(productToSave);
			
			log.info("Producto guardado exitosamente. ID: {}, Nombre: {}", 
	                 productSaved.getId(), productSaved.getCode());
			
			return _productMapper.productToProductDTO(productSaved);
			
		} catch (ProductAlreadyExistsException pae) {
			throw pae;
		} catch (Exception e) {
			log.error("Error al guardar el producto: {}", e.getMessage());
			throw e;
		}
		
	}

	@Override
	public ProductDTO getProduct(Long id) throws Exception {
		
		return _productRepository.findById(id)
				.map(_productMapper::productToProductDTO)
				.orElseThrow(() -> new ProductNotFoundException(id));
	}

	@Override
	public ProductDTO updateProduct(ProductDTO dto, Long id) throws Exception {
		
		if (dto == null) {
		    throw new IllegalArgumentException("ProductDTO no puede ser nulo");
		}
		
		Product productToUpdate = _productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
		productToUpdate.setName(dto.name());

		Product productUpdated = _productRepository.save(productToUpdate);

		return _productMapper.productToProductDTO(productUpdated);
	}

	@Override
	public Page<ProductDTO> getAllProducts(int page, int size, String sortBy, String direction, String query) {
		Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
        Specification<Product> spec = ProductSpecifications.withQuery(query);
		Pageable pageable = PageRequest.of(page, size, sort);
		return _productRepository.findAll(spec, pageable).map(_productMapper::productToProductDTO);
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
	
	private boolean productExists(Product product) {
	    return _productRepository.existsByCode(product.getCode());
	}

	@Override
	public List<ProductDTO> getProductsByName(String name) {
		
		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("El nombre del producto no puede ser nulo o vacío");
		}
		
		return _productRepository.findByNameContainingIgnoreCase(name).stream()
				.map(_productMapper::productToProductDTO)
				.toList();
	}

	
}
