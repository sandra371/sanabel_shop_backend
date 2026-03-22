package com.sanabel.sanabel_shop.repository;

import com.sanabel.sanabel_shop.dto.ProductDTO;
import com.sanabel.sanabel_shop.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByProductNameContainingIgnoreCase(String name);
    List<Product> findByCategoryIgnoreCase(String category);
}