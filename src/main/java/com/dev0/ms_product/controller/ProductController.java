package com.dev0.ms_product.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dev0.ms_product.dto.ProductCreateDTO;
import com.dev0.ms_product.dto.ProductDTO;
import com.dev0.ms_product.service.ProductService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping(path = "/products")
public class ProductController {
	
	private final ProductService _productService;
	
	public ProductController(ProductService productService) {
		this._productService = productService;
	}
	
	@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<ProductDTO>> getAllProducts(){
		List<ProductDTO> products = _productService.getAllProducts();
		return ResponseEntity.ok(products);
	}
	
	/*@GetMapping
	public List<ProductDTO> getProductsCloseToExpiration(){
		return _productService.getProductsCloseToExpiration();
	}*/
	
	@GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ProductDTO> getProduct(@PathVariable Long id) throws Exception {
		ProductDTO product = _productService.getProduct(id);
		return ResponseEntity.ok(product);
	}
	
	@GetMapping(path = "/search/{name}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<ProductDTO>> getProductsByName(@PathVariable String name) {
		List<ProductDTO> products = _productService.getProductsByName(name);
		return ResponseEntity.ok(products);
	}
	
	@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ProductDTO> saveProduct(@Valid @RequestBody ProductCreateDTO dto) {
		ProductDTO createdProduct = _productService.saveProduct(dto);
	    return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
	}
	
	@PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductDTO dto) throws Exception {
		ProductDTO updatedProduct = _productService.updateProduct(dto, id);
	    return ResponseEntity.ok(updatedProduct);
	}
	
	
	
}
