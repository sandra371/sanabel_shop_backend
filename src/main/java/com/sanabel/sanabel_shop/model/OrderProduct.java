package com.sanabel.sanabel_shop.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "order_products")
public class OrderProduct {

    @EmbeddedId
    private OrderProductKey id = new OrderProductKey();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("orderId")
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("productId")
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;

    @PositiveOrZero
    private double priceAtOrder;

    @Enumerated(EnumType.STRING)
    private SpicinessLevel spicinessLevel;


    public OrderProduct() {}

    public OrderProduct(Order order, Product product, int quantity, SpicinessLevel spicinessLevel) {
        this.order = order;
        this.product = product;
        this.quantity = quantity;
        this.priceAtOrder = product.getProductPrice();
        this.id = new OrderProductKey(order.getId(), product.getId());
        this.spicinessLevel = spicinessLevel;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrderProduct)) return false;
        OrderProduct that = (OrderProduct) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    public OrderProductKey getId() { return this.id; }
    public Order getOrder() { return this.order; }
    public Product getProduct() { return this.product; }
    public int getQuantity() { return this.quantity; }
    public double getPriceAtOrder() { return this.priceAtOrder; }
    public SpicinessLevel getSpicinessLevel() { return this.spicinessLevel; }

    public void setId(OrderProductKey id) { this.id = id; }
    public void setOrder(Order order) { this.order = order; }
    public void setProduct(Product product) { this.product = product; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPriceAtOrder(double priceAtOrder) { this.priceAtOrder = priceAtOrder; }
    public void setSpicinessLevel(SpicinessLevel spicinessLevel) { this.spicinessLevel = spicinessLevel; }
}