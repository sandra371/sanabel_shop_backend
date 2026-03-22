
package com.sanabel.sanabel_shop.util;

import com.sanabel.sanabel_shop.model.Order;
import com.sanabel.sanabel_shop.model.OrderProduct;

import java.util.List;

public class PriceCalculator {

    public static double calculateTotalPrice(List<OrderProduct> orderProducts) {
        if (orderProducts == null) return 0;

        return orderProducts.stream()
                .mapToDouble(op -> op.getPriceAtOrder() * op.getQuantity())
                .sum();
    }

    public static double calculateTotal(Order order) {
        if (order == null || order.getOrderProducts() == null) return 0;

        return calculateTotalPrice(order.getOrderProducts());
    }
}