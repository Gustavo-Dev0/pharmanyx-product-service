package com.dev0.ms_product.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.dev0.ms_product.dto.CreateDiscountDTO;
import com.dev0.ms_product.dto.DiscountDTO;
import com.dev0.ms_product.entity.Discount;
import com.dev0.ms_product.entity.Product;
import com.dev0.ms_product.mapper.DiscountMapper;
import com.dev0.ms_product.repository.DiscountRepository;
import com.dev0.ms_product.service.DiscountService;
import com.dev0.ms_product.service.ProductService;

@Service
public class DiscountServiceImpl implements DiscountService {
	
	public final DiscountRepository _repository;
	
	public final ProductService _productService;
	
	public final DiscountMapper _mapper;
	
	public DiscountServiceImpl( DiscountRepository repository, ProductService productService, DiscountMapper mapper ) {
		this._repository = repository;
		this._productService = productService;
		this._mapper = mapper;
		
	}

	@Override
	public DiscountDTO saveDiscount(CreateDiscountDTO dto) {
		
		Discount discountToSave = _mapper.createDiscountDtoToDiscount(dto);
		
		List<Long> idList = dto.getSpecificProductIds(); 
		
		if(dto.getIsApplicableToAllProducts()) {
			discountToSave.setSpecificProducts(null);
			
		} else if(idList != null && !idList.isEmpty()) {
			List<Product> productList = dto.getSpecificProductIds().stream()
			        .map(productId -> {
			        	if(_productService.existsById(productId)) {
		        			Product product = new Product();
		        			product.setId(productId);
		        			return product;
		        		}
			        	
			        	throw new RuntimeException("Product not found");
			        	
			        })
			        .collect(Collectors.toList());
			
			;
			discountToSave.setSpecificProducts(productList);
		} else {
			throw new RuntimeException("Discount not correct");
		}

		
		Discount discountSaved = _repository.save(discountToSave);
		
		
		return _mapper.discountToDiscountDto(discountSaved);
	}

	@Override
	public DiscountDTO getDiscount(Long id) throws Exception {
		
		Discount discount = _repository.findById(id).orElseThrow(() -> new RuntimeException());
		
		return _mapper.discountToDiscountDto(discount);
	}

	@Override
	public DiscountDTO updateDiscount(DiscountDTO dto, Long id) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DiscountDTO> getAllDiscounts() {
		
		return _repository.findAll().stream()
				.map(_mapper::discountToDiscountDto)
				.toList();
	}

	@Override
	public DiscountDTO getDiscountByProduct(Long productId) {
		Product product = new Product();
		product.setId(productId);
		_repository.findActiveDiscounts(product, LocalDateTime.now());
		return null;
	}

}
