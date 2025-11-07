package com.dev0.ms_product.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import com.dev0.ms_product.dto.ProductCreateDTO;
import com.dev0.ms_product.dto.ProductDTO;
import com.dev0.ms_product.entity.Product;

public class ProductMapperTest {

    private ProductMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(ProductMapper.class);
    }

    @Test
    void productToProductDTO_shouldMapFields() {
        Product p = new Product();
        p.setId(10L);
        p.setCode("P-001");
        p.setName("TestProduct");
        p.setLaboratory("Acme Labs");
        p.setSanitaryRegistration("SR-123");
        p.setPurchasePrice(BigDecimal.valueOf(99.99));
        p.setRequiresPrescription(Boolean.TRUE);

        ProductDTO dto = mapper.productToProductDTO(p);

        assertEquals(p.getId(), dto.id());
        assertEquals(p.getCode(), dto.code());
        assertEquals(p.getName(), dto.name());
        assertEquals(p.getLaboratory(), dto.laboratory());
        assertEquals(p.getSanitaryRegistration(), dto.sanitaryRegistration());
        assertEquals(p.getPurchasePrice(), dto.purchasePrice());
        assertEquals(p.getRequiresPrescription(), dto.requiresPrescription());
    }

    @Test
    void productDTOToProduct_shouldMapFields() {
        ProductDTO dto = new ProductDTO(
            20L,
            "P-002",
            "AnotherProduct",
            "Best Labs",
            "SR-456",
            BigDecimal.valueOf(10.5),
            Boolean.FALSE,
            "Active",
            List.of()
        );

        Product p = mapper.productDTOToProduct(dto);

        assertEquals(dto.id(), p.getId());
        assertEquals(dto.code(), p.getCode());
        assertEquals(dto.name(), p.getName());
        assertEquals(dto.laboratory(), p.getLaboratory());
        assertEquals(dto.sanitaryRegistration(), p.getSanitaryRegistration());
        assertEquals(dto.purchasePrice(), p.getPurchasePrice());
        assertEquals(dto.requiresPrescription(), p.getRequiresPrescription());
    }

    @Test
    void productCreateDTOToProduct_shouldMapFields() {
        ProductCreateDTO createDto = new ProductCreateDTO(
            "P-003",
            "CreateProduct",
            "New Labs",
            "SR-789",
            BigDecimal.valueOf(5.0),
            Boolean.FALSE,
            null,
            List.of()
        );

        Product p = mapper.productCreateDTOToProduct(createDto);

        assertNull(p.getId());
        assertEquals(createDto.code(), p.getCode());
        assertEquals(createDto.name(), p.getName());
        assertEquals(createDto.laboratory(), p.getLaboratory());
        assertEquals(createDto.sanitaryRegistration(), p.getSanitaryRegistration());
        assertEquals(createDto.purchasePrice(), p.getPurchasePrice());
        assertEquals(createDto.requiresPrescription(), p.getRequiresPrescription());
    }
}
