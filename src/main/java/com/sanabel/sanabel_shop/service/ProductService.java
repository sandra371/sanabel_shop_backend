package com.sanabel.sanabel_shop.service;

import com.sanabel.sanabel_shop.dto.ProductDTO;
import com.sanabel.sanabel_shop.model.Product;

import java.util.List;

public interface ProductService {

    List<ProductDTO> getAllProducts();

    ProductDTO getProductById(Long id);

    List<ProductDTO> searchProductsByName(String name);

    List<ProductDTO> getProductsByCategory(String category);

    ProductDTO createProduct(ProductDTO productDTO);

    ProductDTO updateProduct(Long id, ProductDTO productDTO);

    void deleteProduct(Long id);

    Product getProductByIdEntity(Long id);
}