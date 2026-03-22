package com.sanabel.sanabel_shop.repository.mapper;

import com.sanabel.sanabel_shop.dto.OrderDTO;
import com.sanabel.sanabel_shop.dto.OrderProductDTO;
import com.sanabel.sanabel_shop.model.*;
import com.sanabel.sanabel_shop.service.ProductService;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    private final OrderProductMapper orderProductMapper;

    public OrderMapper(OrderProductMapper orderProductMapper) {
        this.orderProductMapper = orderProductMapper;
    }

    public OrderDTO toDTO(Order order) {
        if (order == null) return null;

        List<OrderProductDTO> products = order.getOrderProducts() != null
                ? order.getOrderProducts().stream()
                .filter(op -> op.getProduct() != null)
                .map(orderProductMapper::toDTO)
                .collect(Collectors.toList())
                : new ArrayList<>();

        double total = products.stream()
                .mapToDouble(p -> p.getPriceAtOrder() * p.getQuantity())
                .sum();

        return new OrderDTO(
                order.getId(),
                order.getUser() != null ? order.getUser().getId() : null,
                order.getShippingAddress(),
                order.getStatus() != null ? order.getStatus().name() : null,
                total,
                order.getOrderDate(),
                products
        );
    }


    public Order toEntity(OrderDTO dto, User user, ProductService productService) {
        if (dto == null) return null;

        Order order = new Order();
        if(dto.getId() != null) order.setId(dto.getId());

        order.setUser(user);
        order.setShippingAddress(dto.getShippingAddress());
        order.setStatus(dto.getStatus() != null ? OrderStatus.valueOf(dto.getStatus()) : OrderStatus.TEMP);
        order.setOrderDate(dto.getOrderDate());

        List<OrderProduct> orderProducts = new ArrayList<>();
        if (dto.getOrderProducts() != null) {
            for (OrderProductDTO opdto : dto.getOrderProducts()) {
                Product product = productService.getProductByIdEntity(opdto.getProductId());
                if(product != null){
                    orderProducts.add(orderProductMapper.toEntity(opdto, order, product));
                }
            }
        }
        order.setOrderProducts(orderProducts);

        return order;
    }
}