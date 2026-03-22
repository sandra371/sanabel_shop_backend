package com.sanabel.sanabel_shop.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;
@Entity
@Table(
        name = "products",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "product_name")
        }
)
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "Product name is required")
    @Size(max = 255, message = "Product name too long")
    private String productName;

    @Size(max = 500)
    private String productPhoto;

    @Column(nullable = false)
    @PositiveOrZero(message = "Product price cannot be negative")
    private double productPrice;

    @Column(nullable = false)
    @Min(value = 0, message = "Stock cannot be negative")
    private int stock;

    @Size(max = 1000)
    private String productDescription;

    @Size(max = 500)
    private String ingredients;

    @Size(max = 50)
    private String expirationDate;

    @Size(max = 50)
    private String weight;

    @Size(max = 100)
    private String category;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Favorite> favorites = new ArrayList<>();

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderProduct> orderProducts = new ArrayList<>();

    public Product() {}

    public Product(String productName, String productPhoto, double productPrice, int stock,
                   String productDescription, String ingredients, String expirationDate,
                   String weight, String category) {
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