package com.sanabel.sanabel_shop.service;

import com.sanabel.sanabel_shop.dto.OrderDTO;
import com.sanabel.sanabel_shop.model.SpicinessLevel;

import java.util.List;

public interface OrderService {

    OrderDTO getOrderById(Long id);

    List<OrderDTO> getOrdersByUserId(Long userId);

    OrderDTO getPendingOrderByUserId(Long userId);

    OrderDTO addProductToPendingOrder(
            Long userId,
            Long productId,
            int quantity,
            SpicinessLevel spicinessLevel
    );

    OrderDTO removeProductFromPendingOrder(Long userId, Long productId);

    OrderDTO closePendingOrder(Long userId, String shippingAddress);

    void deleteOrder(Long id);
}