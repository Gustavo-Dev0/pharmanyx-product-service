package com.dev0.ms_product.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import com.dev0.ms_product.dto.ProductCreateDTO;
import com.dev0.ms_product.dto.ProductDTO;
import com.dev0.ms_product.service.ProductService;

import jakarta.validation.Valid;

@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:9876"})
@RestController
@RequestMapping(path = "/products")
public class ProductController {
	
	private final ProductService _productService;
	
	public ProductController(ProductService productService) {
		this._productService = productService;
	}
	
	@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Page<ProductDTO>> getAllProducts(@RequestParam(defaultValue = "0") int page,
                                                           @RequestParam(defaultValue = "10") int size,
                                                           @RequestParam(defaultValue = "id") String sortBy,
                                                           @RequestParam(defaultValue = "asc") String direction,
                                                           @RequestParam(defaultValue = "") String query){
		Page<ProductDTO> products = _productService.getAllProducts(page, size, sortBy, direction, query);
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
