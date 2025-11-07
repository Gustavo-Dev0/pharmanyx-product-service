package com.dev0.ms_product.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.dev0.ms_product.dto.ProductCreateDTO;
import com.dev0.ms_product.dto.ProductDTO;
import com.dev0.ms_product.entity.Product;
import com.dev0.ms_product.exception.ProductNotFoundException;
import com.dev0.ms_product.exception.ProductAlreadyExistsException;
import com.dev0.ms_product.mapper.ProductMapper;
import com.dev0.ms_product.repository.ProductRepository;
import com.dev0.ms_product.service.impl.ProductServiceImpl;
import com.dev0.ms_product.helper.ProductHelper;

@ExtendWith(MockitoExtension.class)
@DisplayName("ProductService")
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductServiceImpl productService;

    @Captor
    private ArgumentCaptor<Product> productCaptor;

    private Product product;
    private ProductDTO productDTO;
    private ProductCreateDTO productCreateDTO;

    @BeforeEach
    void setUp() {
        product = mapToProduct(ProductHelper.createProductDTO());
        productDTO = ProductHelper.createProductDTO();
        productCreateDTO = ProductHelper.createProductCreateDTO();
    }

    @Nested
    @DisplayName("Save Product")
    class SaveProductTests {

        @Test
        @DisplayName("Debe guardar producto exitosamente")
        void shouldReturnSavedProductDTO() {
            when(productMapper.productCreateDTOToProduct(any(ProductCreateDTO.class))).thenReturn(product);
            when(productRepository.save(any(Product.class))).thenReturn(product);
            when(productMapper.productToProductDTO(product)).thenReturn(productDTO);

            ProductDTO result = productService.saveProduct(productCreateDTO);

            assertNotNull(result);
            assertEquals(productDTO.id(), result.id());
            assertEquals(productDTO.name(), result.name());
            
            verify(productRepository).existsByCode(productCreateDTO.code());
            verify(productMapper).productCreateDTOToProduct(productCreateDTO);
            verify(productRepository).save(product);
            verify(productMapper).productToProductDTO(product);
            verifyNoMoreInteractions(productRepository, productMapper);
        }

        @Test
        @DisplayName("Debe lanzar excepción al guardar con DTO nulo")
        void withNullDTO_shouldThrow() {
            assertThrows(IllegalArgumentException.class, () -> productService.saveProduct(null));
            verifyNoInteractions(productRepository, productMapper);
        }

        @Test
        @DisplayName("Debe lanzar ProductAlreadyExistsException cuando ya existe producto con mismo código")
        void whenDuplicateCode_shouldThrow() {
            when(productMapper.productCreateDTOToProduct(any(ProductCreateDTO.class))).thenReturn(product);
            when(productRepository.existsByCode(product.getCode())).thenReturn(true);

            assertThrows(ProductAlreadyExistsException.class, () -> productService.saveProduct(productCreateDTO));

            verify(productMapper).productCreateDTOToProduct(productCreateDTO);
            verify(productRepository).existsByCode(product.getCode());
            verify(productRepository, never()).save(any());
        }
    }

    @Nested
    @DisplayName("Get Product")
    class GetProductTests {

        @Test
        @DisplayName("Debe retornar producto cuando existe")
        void whenExists_shouldReturnDTO() throws Exception {
            when(productRepository.findById(1L)).thenReturn(Optional.of(product));
            when(productMapper.productToProductDTO(product)).thenReturn(productDTO);

            ProductDTO result = productService.getProduct(1L);

            assertNotNull(result);
            assertEquals(productDTO.id(), result.id());
            verify(productRepository).findById(1L);
            verify(productMapper).productToProductDTO(product);
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando producto no existe")
        void whenNotExists_shouldThrow() {
            when(productRepository.findById(999L)).thenReturn(Optional.empty());

            ProductNotFoundException exception = assertThrows(
                ProductNotFoundException.class,
                () -> productService.getProduct(999L)
            );
            
            assertNotNull(exception.getMessage());
            verify(productRepository).findById(999L);
            verifyNoMoreInteractions(productRepository);
        }

        @ParameterizedTest
        @ValueSource(longs = {0L, -1L, -999L})
        @DisplayName("Debe lanzar excepción con IDs inválidos")
        void withInvalidId_shouldThrow(Long invalidId) {
            when(productRepository.findById(invalidId)).thenReturn(Optional.empty());

            assertThrows(ProductNotFoundException.class, () -> productService.getProduct(invalidId));
        }
    }

    @Nested
    @DisplayName("Update Product")
    class UpdateProductTests {

        @Test
        @DisplayName("Debe actualizar producto exitosamente")
        void whenExists_shouldUpdateAndReturnDTO() throws Exception {
            ProductDTO updatedDto = ProductHelper.createProductDTO();

            when(productRepository.findById(1L)).thenReturn(Optional.of(product));
            when(productRepository.save(any(Product.class))).thenAnswer(inv -> inv.getArgument(0));
            when(productMapper.productToProductDTO(any(Product.class))).thenReturn(updatedDto);

            ProductDTO result = productService.updateProduct(updatedDto, 1L);

            assertEquals(updatedDto.name(), result.name());
            
            verify(productRepository).findById(1L);
            verify(productRepository).save(productCaptor.capture());
            assertEquals(updatedDto.name(), productCaptor.getValue().getName());
        }

        @Test
        @DisplayName("Debe lanzar excepción al actualizar producto inexistente")
        void whenNotExists_shouldThrow() {
            ProductDTO updatedDto = ProductHelper.createProductDTO();
            when(productRepository.findById(999L)).thenReturn(Optional.empty());

            assertThrows(
                ProductNotFoundException.class,
                () -> productService.updateProduct(updatedDto, 999L)
            );
            verify(productRepository).findById(999L);
            verify(productRepository, never()).save(any());
        }

        @Test
        @DisplayName("Debe lanzar excepción al actualizar con DTO nulo")
        void withNullDTO_shouldThrow() {
            assertThrows(
                IllegalArgumentException.class,
                () -> productService.updateProduct(null, 1L)
            );
            verifyNoInteractions(productRepository);
        }

        @Test
        @DisplayName("Debe preservar campos no actualizados")
        void shouldPreserveUnchangedFields() throws Exception {
            ProductDTO partialUpdate = ProductHelper.createProductDTO();

            when(productRepository.findById(1L)).thenReturn(Optional.of(product));
            when(productRepository.save(any(Product.class))).thenAnswer(inv -> inv.getArgument(0));
            when(productMapper.productToProductDTO(any(Product.class))).thenReturn(partialUpdate);

            productService.updateProduct(partialUpdate, 1L);

            verify(productRepository).save(productCaptor.capture());
            Product savedProduct = productCaptor.getValue();
            assertEquals(product.getLaboratory(), savedProduct.getLaboratory());
            assertEquals(product.getPurchasePrice(), savedProduct.getPurchasePrice());
        }
    }

    @Nested
    @DisplayName("Get All Products")
    class GetAllProductsTests {

        @Test
        @DisplayName("Debe retornar página de productos")
        void shouldReturnPageOfDTOs() {
            Pageable pageable = PageRequest.of(0, 10, Sort.by("id"));
            Page<Product> productPage = new PageImpl<>(List.of(product), pageable, 1);
            
            when(productRepository.findAll(pageable)).thenReturn(productPage);
            when(productMapper.productToProductDTO(product)).thenReturn(productDTO);

            Page<ProductDTO> result = productService.getAllProducts(0, 10, "id", "asc", "");

            assertNotNull(result);
            assertEquals(1, result.getTotalElements());
            assertEquals(productDTO.id(), result.getContent().getFirst().id());
            verify(productRepository).findAll(pageable);
        }

        @Test
        @DisplayName("Debe retornar página vacía cuando no hay productos")
        void whenEmpty_shouldReturnEmptyPage() {
            Pageable pageable = PageRequest.of(0, 10, Sort.by("id"));
            Page<Product> emptyPage = new PageImpl<>(Collections.emptyList(), pageable, 0);

            when(productRepository.findAll(pageable)).thenReturn(emptyPage);

            Page<ProductDTO> result = productService.getAllProducts(0, 10, "id", "asc", "");

            assertNotNull(result);
            assertTrue(result.isEmpty());
            verify(productRepository).findAll(pageable);
        }

        @Test
        @DisplayName("Debe retornar múltiples productos en la página")
        void withMultipleProducts_shouldReturnAllInPage() {
            Product product2 = mapToProduct(ProductHelper.createProductDTO());
            product2.setId(2L);
            ProductDTO productDTO2 = ProductHelper.createProductDTO();
            
            Pageable pageable = PageRequest.of(0, 10, Sort.by("id"));
            Page<Product> productPage = new PageImpl<>(List.of(product, product2), pageable, 2);

            when(productRepository.findAll(pageable)).thenReturn(productPage);
            when(productMapper.productToProductDTO(product)).thenReturn(productDTO);
            when(productMapper.productToProductDTO(product2)).thenReturn(productDTO2);

            Page<ProductDTO> result = productService.getAllProducts(0, 10, "id", "asc", "");

            assertEquals(2, result.getTotalElements());
            verify(productRepository).findAll(pageable);
            verify(productMapper, times(2)).productToProductDTO(any());
        }
    }

    @Nested
    @DisplayName("Exists By Id")
    class ExistsByIdTests {

        @Test
        @DisplayName("Debe retornar true si producto existe")
        void whenExists_shouldReturnTrue() {
            when(productRepository.existsById(1L)).thenReturn(true);

            Boolean result = productService.existsById(1L);

            assertTrue(result);
            verify(productRepository).existsById(1L);
        }

        @Test
        @DisplayName("Debe retornar false si producto no existe")
        void whenNotExists_shouldReturnFalse() {
            when(productRepository.existsById(999L)).thenReturn(false);

            Boolean result = productService.existsById(999L);

            assertFalse(result);
            verify(productRepository).existsById(999L);
        }
    }

    @Nested
    @DisplayName("Search By Name")
    class SearchByNameTests {

        @Test
        @DisplayName("Debe encontrar productos por nombre")
        void shouldReturnMatchingDTOs() {
            when(productRepository.findByNameContainingIgnoreCase("Aspirin"))
                .thenReturn(List.of(product));
            when(productMapper.productToProductDTO(product)).thenReturn(productDTO);

            List<ProductDTO> result = productService.getProductsByName("Aspirin");

            assertEquals(1, result.size());
            assertEquals(productDTO.name(), result.getFirst().name());
            verify(productRepository).findByNameContainingIgnoreCase("Aspirin");
        }

        @Test
        @DisplayName("Debe retornar lista vacía cuando no hay coincidencias")
        void whenNoMatches_shouldReturnEmpty() {
            when(productRepository.findByNameContainingIgnoreCase("NonExistent"))
                .thenReturn(Collections.emptyList());

            List<ProductDTO> result = productService.getProductsByName("NonExistent");

            assertTrue(result.isEmpty());
            verify(productRepository).findByNameContainingIgnoreCase("NonExistent");
        }

        @Test
        @DisplayName("Debe manejar búsqueda case-insensitive")
        void shouldBeCaseInsensitive() {
            when(productRepository.findByNameContainingIgnoreCase("aspirin"))
                .thenReturn(List.of(product));
            when(productMapper.productToProductDTO(product)).thenReturn(productDTO);

            List<ProductDTO> result = productService.getProductsByName("aspirin");

            assertEquals(1, result.size());
            verify(productRepository).findByNameContainingIgnoreCase("aspirin");
        }

        @Test
        @DisplayName("Debe lanzar excepción con nombre nulo")
        void withNullName_shouldThrow() {
            assertThrows(
                IllegalArgumentException.class,
                () -> productService.getProductsByName(null)
            );
            verifyNoInteractions(productRepository);
        }
    }

    private Product mapToProduct(ProductDTO dto) {
        Product p = new Product();
        p.setId(dto.id());
        p.setCode(dto.code());
        p.setName(dto.name());
        p.setLaboratory(dto.laboratory());
        p.setSanitaryRegistration(dto.sanitaryRegistration());
        p.setPurchasePrice(dto.purchasePrice());
        p.setRequiresPrescription(dto.requiresPrescription());
        return p;
    }
}