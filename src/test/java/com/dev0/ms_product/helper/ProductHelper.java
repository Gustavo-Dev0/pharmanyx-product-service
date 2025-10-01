package com.dev0.ms_product.helper;

import java.math.BigDecimal;
import java.util.Collections;

import com.dev0.ms_product.dto.ProductCreateDTO;
import com.dev0.ms_product.dto.ProductDTO;

public class ProductHelper {
	
    // Helper methods
    public static ProductDTO createProductDTO() {
        return ProductDTO.builder()
                .id(1L)
                .code("P001")
                .name("Aspirin")
                .laboratory("LabX")
                .sanitaryRegistration("SR123")
                .purchasePrice(BigDecimal.valueOf(10.5))
                .requiresPrescription(false)
                .presentations(Collections.emptyList())
                .build();
    }

    public static ProductCreateDTO createProductCreateDTO() {
        return ProductCreateDTO.builder()
                .code("P001")
                .name("Aspirin")
                .laboratory("LabX")
                .sanitaryRegistration("SR123")
                .purchasePrice(BigDecimal.valueOf(10.5))
                .requiresPrescription(false)
                .status("ACTIVE")
                .presentations(Collections.emptyList())
                .build();
    }

}
