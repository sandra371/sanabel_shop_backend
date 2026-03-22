package com.sanabel.sanabel_shop.service;

import com.sanabel.sanabel_shop.dto.ProductDTO;
import com.sanabel.sanabel_shop.exception.ProductNotFoundException;
import com.sanabel.sanabel_shop.model.Product;
import com.sanabel.sanabel_shop.repository.ProductRepository;
import com.sanabel.sanabel_shop.repository.mapper.ProductMapper;
import com.sanabel.sanabel_shop.util.ValidationUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository,
                              ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        logger.info("Fetching all products");

        return productRepository.findAll()
                .stream()
                .map(productMapper::toDTO)
                .toList();
    }

    @Override
    public ProductDTO getProductById(Long id) {
        ValidationUtils.validateId(id, "Product ID");

        logger.info("Fetching product with ID: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        return productMapper.toDTO(product);
    }

    @Override
    public List<ProductDTO> searchProductsByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return List.of();
        }

        return productRepository.findByProductNameContainingIgnoreCase(name)
                .stream()
                .map(productMapper::toDTO)
                .toList();
    }

    @Override
    public ProductDTO createProduct(ProductDTO dto) {
        ValidationUtils.validateNotBlank(dto.getProductName(), "Product name");

        logger.info("Creating product: {}", dto.getProductName());

        Product product = productMapper.toEntity(dto);

        Product saved = productRepository.save(product);

        logger.info("Product created with ID: {}", saved.getId());

        return productMapper.toDTO(saved);
    }

    @Override
    public ProductDTO updateProduct(Long id, ProductDTO dto) {
        ValidationUtils.validateId(id, "Product ID");

        logger.info("Updating product with ID: {}", id);

        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        productMapper.updateEntityFromDTO(dto, existing);

        Product updated = productRepository.save(existing);

        logger.info("Product updated with ID: {}", updated.getId());

        return productMapper.toDTO(updated);
    }

    @Override
    public void deleteProduct(Long id) {
        ValidationUtils.validateId(id, "Product ID");

        if (!productRepository.existsById(id)) {
            logger.warn("Attempt to delete non-existing product with ID: {}", id);
            throw new ProductNotFoundException(id);
        }

        productRepository.deleteById(id);

        logger.info("Deleted product with ID: {}", id);
    }

    @Override
    public Product getProductByIdEntity(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Override
    public List<ProductDTO> getProductsByCategory(String category) {

        ValidationUtils.validateNotBlank(category, "Category");

        return productRepository.findByCategoryIgnoreCase(category)
                .stream()
                .map(productMapper::toDTO)
                .toList();
    }
}