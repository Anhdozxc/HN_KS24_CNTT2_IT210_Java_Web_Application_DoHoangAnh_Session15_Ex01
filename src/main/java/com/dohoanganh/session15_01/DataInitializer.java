package com.dohoanganh.session15_01;

import com.dohoanganh.session15_01.entity.Product;
import com.dohoanganh.session15_01.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initProductData(ProductRepository productRepository) {
        return args -> {
            // Chỉ thêm dữ liệu mẫu khi DB đang trống để tránh insert lặp lại
            if (productRepository.count() == 0) {
                productRepository.save(new Product("iPhone 11", "Điện thoại", 8_500_000D, 10));
                productRepository.save(new Product("Galaxy A54", "Điện thoại", 10_000_000D, 5));
                productRepository.save(new Product("Xiaomi Note", "Điện thoại", 9_700_000D, 0));
                productRepository.save(new Product("MacBook Air", "Laptop", 21_000_000D, 3));
            }
        };
    }
}

