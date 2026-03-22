package com.sanabel.sanabel_shop.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id", nullable = false)
    private User user;

    @Column(nullable = true, length = 500)
    @Size(max = 500, message = "Shipping address too long")
    private String shippingAddress;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private OrderStatus status = OrderStatus.TEMP;

    private double totalPrice;

    @Column(updatable = false)
    private LocalDateTime orderDate;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderProduct> orderProducts = new ArrayList<>();



    public Order() {}

    public Order(User user, String shippingAddress, OrderStatus status, List<OrderProduct> orderProducts) {
        this.user = user;
        this.shippingAddress = shippingAddress;
        this.status = status;
        this.orderProducts = orderProducts != null ? orderProducts : new ArrayList<>();
        this.totalPrice = calculateTotalPrice();
        this.orderDate = LocalDateTime.now();
    }

    public void addOrderProduct(OrderProduct op) {
        this.orderProducts.add(op);
        op.setOrder(this);
        this.totalPrice = calculateTotalPrice();
    }

    public void removeOrderProduct(OrderProduct op) {
        this.orderProducts.remove(op);
        op.setOrder(null);
        this.totalPrice = calculateTotalPrice();
    }

    private double calculateTotalPrice() {
        return this.orderProducts.stream()
                .mapToDouble(op -> op.getPriceAtOrder() * op.getQuantity())
                .sum();
    }

    @PrePersist
    protected void onCreate() {
        this.orderDate=LocalDateTime.now();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order)) return false;
        Order order = (Order) o;
        return id != null && id.equals(order.getId());
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    public Long getId() { return this.id; }
    public User getUser() { return this.user; }
    public String getShippingAddress() { return this.shippingAddress; }
    public OrderStatus getStatus() { return this.status; }
    public double getTotalPrice() { return this.totalPrice; }
    public LocalDateTime getOrderDate() { return this.orderDate; }
    public List<OrderProduct> getOrderProducts() { return this.orderProducts; }


    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public void setTotalPrice(double totalPrice) {this.totalPrice = totalPrice;}
    public void setOrderProducts(List<OrderProduct> orderProducts) {
        this.orderProducts = orderProducts;
        this.totalPrice = calculateTotalPrice();
    }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

}