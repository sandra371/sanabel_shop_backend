package com.sanabel.sanabel_shop.dto;

import com.sanabel.sanabel_shop.model.SpicinessLevel;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class OrderProductDTO {

    @NotNull(message = "Product ID is required")
    private Long productId;

    @NotBlank(message = "Product name is required")
    private String productName;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;

    private double priceAtOrder;

    private SpicinessLevel spicinessLevel;

    private String productPhoto;


    public OrderProductDTO() {}

    public OrderProductDTO(Long productId, String productName, int quantity, double price, SpicinessLevel spicinessLevel, String productPhoto) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.priceAtOrder = price;
        this.spicinessLevel = spicinessLevel;
        this.productPhoto = productPhoto;
    }

    public Long getProductId() { return this.productId; }
    public String getProductName() { return this.productName; }
    public int getQuantity() { return this.quantity; }
    public double getPriceAtOrder() { return this.priceAtOrder; }
    public SpicinessLevel getSpicinessLevel() { return this.spicinessLevel; }
    public String getProductPhoto() { return this.productPhoto; }

    public void setProductId(Long productId) { this.productId = productId; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPriceAtOrder(double priceAtOrder) { this.priceAtOrder = priceAtOrder; }
    public void setSpicinessLevel(SpicinessLevel spicinessLevel) { this.spicinessLevel = spicinessLevel; }
    public void setProductPhoto(String productPhoto) { this.productPhoto = productPhoto; }
}