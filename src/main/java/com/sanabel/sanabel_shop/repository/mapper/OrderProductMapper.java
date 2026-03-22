package com.sanabel.sanabel_shop.repository.mapper;

import com.sanabel.sanabel_shop.dto.OrderProductDTO;
import com.sanabel.sanabel_shop.model.OrderProduct;
import com.sanabel.sanabel_shop.model.Order;
import com.sanabel.sanabel_shop.model.OrderProductKey;
import com.sanabel.sanabel_shop.model.Product;
import org.springframework.stereotype.Component;

@Component
public class OrderProductMapper {

    public OrderProductDTO toDTO(OrderProduct orderProduct) {
        if(orderProduct == null) return null;

        Product product = orderProduct.getProduct();

        return new OrderProductDTO(
                product != null ? product.getId() : null,
                product != null ? product.getProductName() : null,
                orderProduct.getQuantity(),
                orderProduct.getPriceAtOrder(),
                orderProduct.getSpicinessLevel(),
                product !=null ? product.getProductPhoto() : null
        );
    }

    public OrderProduct toEntity(OrderProductDTO dto, Order order, Product product) {

        if(dto == null) return null;
        if(order == null) throw new IllegalArgumentException("Order cannot be null");
        if(product == null) throw new IllegalArgumentException("Product cannot be null");

        OrderProduct op = new OrderProduct();

        op.setOrder(order);
        op.setProduct(product);
        op.setQuantity(dto.getQuantity());
        op.setSpicinessLevel(dto.getSpicinessLevel());
        op.setPriceAtOrder(product.getProductPrice());


        return op;
    }
}