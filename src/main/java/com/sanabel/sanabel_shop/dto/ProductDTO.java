package com.sanabel.sanabel_shop.dto;

import jakarta.validation.constraints.*;

public class ProductDTO {

    private Long id;

    @NotBlank(message = "Product name is required")
    private String productName;

    private String productPhoto;

    @PositiveOrZero(message = "Product price cannot be negative")
    private double productPrice;

    @Min(value = 0, message = "Stock cannot be negative")
    private int stock;

    private String productDescription;
    private String ingredients;
    private String expirationDate;
    private String weight;
    private String category;



    public ProductDTO() {}

    public ProductDTO(Long id, String productName, String productPhoto, double productPrice,
                      int stock, String productDescription, String ingredients,
                      String expirationDate, String weight, String category) {
        this.id = id;
        this.productName = productName;
        this.productPhoto = productPhoto;
        this.productPrice = productPrice;
        this.stock = stock;
        this.productDescription = productDescription;
        this.ingredients = ingredients;
        this.expirationDate = expirationDate;
        this.weight = weight;
        this.category = category;
    }

    public Long getId() { return this.id; }
    public String getProductName() { return this.productName; }
    public String getProductPhoto() { return this.productPhoto; }
    public double getProductPrice() { return this.productPrice; }
    public int getStock() { return this.stock; }
    public String getProductDescription() { return this.productDescription; }
    public String getIngredients() { return this.ingredients; }
    public String getExpirationDate() { return this.expirationDate; }
    public String getWeight() { return this.weight; }
    public String getCategory() { return this.category; }

    public void setId(Long id) { this.id = id; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setProductPhoto(String productPhoto) { this.productPhoto = productPhoto; }
    public void setProductPrice(double productPrice) { this.productPrice = productPrice; }
    public void setStock(int stock) { this.stock = stock; }
    public void setProductDescription(String productDescription) { this.productDescription = productDescription; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }
    public void setExpirationDate(String expirationDate) { this.expirationDate = expirationDate; }
    public void setWeight(String weight) { this.weight = weight; }
    public void setCategory(String category) { this.category = category; }
}