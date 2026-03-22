package com.sanabel.sanabel_shop.dto;

import jakarta.validation.constraints.NotNull;

public class FavoriteDTO {

    private Long id;

    @NotNull(message = "User ID is required")
    private Long userId;

    private ProductDTO product;

    public FavoriteDTO() {}

    public FavoriteDTO(Long id, Long userId, ProductDTO product) {
        this.id = id;
        this.userId = userId;
        this.product = product;
    }

    public Long getId() { return this.id; }
    public Long getUserId() { return this.userId; }
    public ProductDTO getProduct() { return this.product; }

    public void setId(Long id) { this.id = id; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setProduct(ProductDTO product) { this.product = product; }
}
