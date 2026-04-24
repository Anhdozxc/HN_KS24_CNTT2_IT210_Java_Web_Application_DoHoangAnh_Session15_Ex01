package com.dohoanganh.session15_01.repository;

import com.dohoanganh.session15_01.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Tìm đúng nghiệp vụ: cùng danh mục, giá <= maxPrice và còn hàng (stockQuantity > 0)
    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category,
            Double maxPrice,
            Integer minStock
    );
}

