package com.dev0.ms_product.repository.specification;

import com.dev0.ms_product.entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecifications {

    public static Specification<Product> withQuery(String query) {
        return (root, criteriaQuery, criteriaBuilder) -> {
            if (query == null || query.isBlank()) {
                return criteriaBuilder.conjunction(); // No filtrar
            }

            String searchPattern = "%" + query.toLowerCase() + "%";

            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), searchPattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("laboratory")), searchPattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("sanitaryRegistration")), searchPattern)
            );
        };
    }
}
