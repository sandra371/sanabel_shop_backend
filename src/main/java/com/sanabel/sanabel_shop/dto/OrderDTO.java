package com.sanabel.sanabel_shop.dto;

import com.sanabel.sanabel_shop.model.OrderStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

public class OrderDTO {

    private Long id;
    private Long userId;

    @NotBlank(message = "Shipping address is required")
    private String shippingAddress;

    private String status;
    private double totalPrice;
    private LocalDateTime orderDate;

    @Size(min = 1, message = "Order must contain at least one product")
    private List<OrderProductDTO> orderProducts;

    public OrderDTO() {}

    public OrderDTO(Long id, Long userId, String shippingAddress, String status,
                    double totalPrice, LocalDateTime orderDate,
                    List<OrderProductDTO> orderProducts) {
        this.id = id;
        this.userId = userId;
        this.shippingAddress = shippingAddress;
        this.status = status;
        this.totalPrice = totalPrice;
        this.orderDate = orderDate;
        this.orderProducts = orderProducts;
    }

    public Long getId() { return this.id; }
    public Long getUserId() { return this.userId; }
    public String getShippingAddress() { return this.shippingAddress; }
    public String getStatus() { return this.status; }
    public double getTotalPrice() { return this.totalPrice; }
    public LocalDateTime getOrderDate() { return this.orderDate; }
    public List<OrderProductDTO> getOrderProducts() { return this.orderProducts; }

    public void setId(Long id) { this.id = id; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }
    public void setStatus(String status) { this.status = status; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
    public void setOrderProducts(List<OrderProductDTO> orderProducts) { this.orderProducts = orderProducts; }
}