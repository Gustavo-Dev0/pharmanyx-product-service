package com.dev0.ms_product.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.dev0.ms_product.entity.Discount;
import com.dev0.ms_product.entity.Product;

public interface DiscountRepository extends JpaRepository<Discount, Long> {

	// List<Discount>
	// getAllBySpecificProductsContainsAndStartDateTimeLessThanEqualAndEndDateTimeGreaterThanEqual(Product
	// product, LocalDateTime startDateTime, LocalDateTime endDateTime );
	@Query("SELECT d FROM Discount d " + "WHERE :now BETWEEN d.startDateTime AND d.endDateTime "
			+ "AND :product MEMBER OF d.specificProducts")
	List<Discount> findActiveDiscounts(@Param("product") Product product, @Param("now") LocalDateTime now);

}
