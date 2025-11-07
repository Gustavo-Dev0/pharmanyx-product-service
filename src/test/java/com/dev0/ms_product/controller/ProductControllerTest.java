package com.dev0.ms_product.controller;

import com.dev0.ms_product.dto.ProductCreateDTO;
import com.dev0.ms_product.dto.ProductDTO;
import com.dev0.ms_product.exception.ProductNotFoundException;
import com.dev0.ms_product.helper.ProductHelper;
import com.dev0.ms_product.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
@DisplayName("Product Controller Tests")
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ProductService productService;

    @Nested
    @DisplayName("GET /products")
    class GetAllProducts {
        
        @Test
        @DisplayName("Should return all products with 200 OK")
        void shouldReturnAllProducts() throws Exception {
            List<ProductDTO> products = List.of(ProductHelper.createProductDTO());
            Page<ProductDTO> page = new PageImpl<>(products);
            when(productService.getAllProducts(0, 10, "id", "asc", "")).thenReturn(page);

            mockMvc.perform(get("/products")
                            .param("page", "0")
                            .param("size", "10")
                            .param("sortBy", "id")
                            .param("direction", "asc")
                            .param("query", "")
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.content", hasSize(1)))
                    .andExpect(jsonPath("$.content[0].id", is(1)))
                    .andExpect(jsonPath("$.content[0].name", is("Aspirin")))
                    .andExpect(jsonPath("$.content[0].code", is("P001")));

            verify(productService).getAllProducts(0, 10, "id", "asc", "");
        }

        @Test
        @DisplayName("Should return empty list when no products exist")
        void shouldReturnEmptyList() throws Exception {
            Page<ProductDTO> emptyPage = new PageImpl<>(Collections.emptyList());
            when(productService.getAllProducts(0, 10, "id", "asc", "")).thenReturn(emptyPage);

            mockMvc.perform(get("/products")
                            .param("page", "0")
                            .param("size", "10")
                            .param("sortBy", "id")
                            .param("direction", "asc")
                            .param("query", ""))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.content", hasSize(0)));
        }

        @Test
        @DisplayName("Should return filtered products when query is provided")
        void shouldReturnFilteredProducts() throws Exception {
            List<ProductDTO> products = List.of(ProductHelper.createProductDTO());
            Page<ProductDTO> page = new PageImpl<>(products);
            when(productService.getAllProducts(0, 10, "id", "asc", "Aspirin")).thenReturn(page);

            mockMvc.perform(get("/products")
                            .param("page", "0")
                            .param("size", "10")
                            .param("sortBy", "id")
                            .param("direction", "asc")
                            .param("query", "Aspirin")
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.content", hasSize(1)))
                    .andExpect(jsonPath("$.content[0].name", is("Aspirin")));

            verify(productService).getAllProducts(0, 10, "id", "asc", "Aspirin");
        }
    }

    @Nested
    @DisplayName("GET /products/{id}")
    class GetProductById {
        
        @Test
        @DisplayName("Should return product when exists")
        void shouldReturnProductWhenExists() throws Exception {
            ProductDTO product = ProductHelper.createProductDTO();
            when(productService.getProduct(1L)).thenReturn(product);

            mockMvc.perform(get("/products/{id}", 1L)
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id", is(1)))
                    .andExpect(jsonPath("$.name", is("Aspirin")))
                    .andExpect(jsonPath("$.code", is("P001")));
        }

        @Test
        @DisplayName("Should return 404 when product not found")
        void shouldReturn404WhenNotFound() throws Exception {
            when(productService.getProduct(99L))
                    .thenThrow(new ProductNotFoundException(99L));

            mockMvc.perform(get("/products/{id}", 99L))
                    .andExpect(status().isNotFound());
        }
    }

    @Nested
    @DisplayName("GET /products/search/{name}")
    class SearchProductsByName {
        
        @Test
        @DisplayName("Should return matching products")
        void shouldReturnMatchingProducts() throws Exception {
            List<ProductDTO> products = List.of(ProductHelper.createProductDTO());
            when(productService.getProductsByName("Aspirin")).thenReturn(products);

            mockMvc.perform(get("/products/search/{name}", "Aspirin"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$", hasSize(1)))
                    .andExpect(jsonPath("$[0].name", is("Aspirin")));
        }

        @Test
        @DisplayName("Should return empty list when no matches")
        void shouldReturnEmptyListWhenNoMatches() throws Exception {
            when(productService.getProductsByName("NonExistent"))
                    .thenReturn(Collections.emptyList());

            mockMvc.perform(get("/products/search/{name}", "NonExistent"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$", hasSize(0)));
        }
    }

    @Nested
    @DisplayName("POST /products")
    class CreateProduct {
        
        @Test
        @DisplayName("Should create product with valid data")
        void shouldCreateProductWithValidData() throws Exception {
            ProductCreateDTO createDTO = ProductHelper.createProductCreateDTO();
            ProductDTO createdProduct = ProductHelper.createProductDTO();
            
            when(productService.saveProduct(any(ProductCreateDTO.class)))
                    .thenReturn(createdProduct);

            mockMvc.perform(post("/products")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(createDTO)))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.id", is(1)))
                    .andExpect(jsonPath("$.name", is("Aspirin")))
                    .andExpect(jsonPath("$.code", is("P001")));

            verify(productService).saveProduct(any(ProductCreateDTO.class));
        }

        @Test
        @DisplayName("Should return 400 when validation fails")
        void shouldReturn400WhenValidationFails() throws Exception {
            ProductCreateDTO invalidDTO = ProductCreateDTO.builder().build(); // Sin datos requeridos

            mockMvc.perform(post("/products")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(invalidDTO)))
                    .andExpect(status().isBadRequest());
        }
    }

    @Nested
    @DisplayName("PUT /products/{id}")
    class UpdateProduct {
        
        @Test
        @DisplayName("Should update existing product")
        void shouldUpdateExistingProduct() throws Exception {
            ProductDTO updateDTO = ProductHelper.createProductDTO();
            when(productService.updateProduct(any(ProductDTO.class), eq(1L)))
                    .thenReturn(updateDTO);

            mockMvc.perform(put("/products/{id}", 1L)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(updateDTO)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id", is(1)))
                    .andExpect(jsonPath("$.name", is("Aspirin")));
        }

        @Test
        @DisplayName("Should return 404 when product not found")
        void shouldReturn404WhenNotFound() throws Exception {
            ProductDTO updateDTO = ProductHelper.createProductDTO();
            when(productService.updateProduct(any(ProductDTO.class), eq(99L)))
                    .thenThrow(new ProductNotFoundException(99L));

            mockMvc.perform(put("/products/{id}", 99L)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(updateDTO)))
                    .andExpect(status().isNotFound());
        }
    }

}
