package com.sanabel.sanabel_shop.repository.mapper;

import com.sanabel.sanabel_shop.dto.ProductDTO;
import com.sanabel.sanabel_shop.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductDTO toDTO(Product product) {
        if (product == null) return null;
        return new ProductDTO(
                product.getId(),
                product.getProductName(),
                product.getProductPhoto(),
                product.getProductPrice(),
                product.getStock(),
                product.getProductDescription(),
                product.getIngredients(),
                product.getExpirationDate(),
                product.getWeight(),
                product.getCategory()
        );
    }

    public Product toEntity(ProductDTO dto) {
        if (dto == null) return null;
        Product product = new Product();
        updateEntityFromDTO(dto, product);
        return product;
    }

    public void updateEntityFromDTO(ProductDTO dto, Product product) {
        if (dto == null || product == null) return;

        product.setProductName(dto.getProductName());
        product.setProductPhoto(dto.getProductPhoto());
        product.setProductPrice(dto.getProductPrice());
        product.setStock(dto.getStock());
        product.setProductDescription(dto.getProductDescription());
        product.setIngredients(dto.getIngredients());
        product.setExpirationDate(dto.getExpirationDate());
        product.setWeight(dto.getWeight());
        product.setCategory(dto.getCategory());
    }
}