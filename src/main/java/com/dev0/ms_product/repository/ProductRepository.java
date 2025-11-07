package com.dev0.ms_product.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.dev0.ms_product.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

	//sList<Product> findByExpirationDateLessThan(Date limitDate);
	
	boolean existsById(Long id);
	
	boolean existsByCode(String code);
	
	List<Product> findByNameContainingIgnoreCase(String name);
}
