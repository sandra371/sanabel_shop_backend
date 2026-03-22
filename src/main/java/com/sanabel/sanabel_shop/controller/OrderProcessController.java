package com.sanabel.sanabel_shop.controller;

import com.sanabel.sanabel_shop.dto.OrderDTO;
import com.sanabel.sanabel_shop.dto.OrderProductDTO;
import com.sanabel.sanabel_shop.model.SpicinessLevel;
import com.sanabel.sanabel_shop.service.OrderService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderProcessController {

    private final OrderService orderService;

    public OrderProcessController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDTO> getOrder(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderDTO>> getUserOrders(@PathVariable Long userId) {
        return ResponseEntity.ok(orderService.getOrdersByUserId(userId));
    }

    @GetMapping("/user/{userId}/pending")
    public ResponseEntity<OrderDTO> getPending(@PathVariable Long userId) {
        return ResponseEntity.ok(orderService.getPendingOrderByUserId(userId));
    }

    @PostMapping("/user/{userId}/add")
    public ResponseEntity<OrderDTO> addProduct(
            @PathVariable Long userId,
            @RequestParam Long productId,
            @RequestParam int quantity,
            @RequestParam(required = false) SpicinessLevel spicinessLevel
    ) {

        SpicinessLevel level = spicinessLevel != null
                ? spicinessLevel
                : SpicinessLevel.MILD;

        return ResponseEntity.ok(
                orderService.addProductToPendingOrder(userId, productId, quantity, level)
        );
    }

    @PostMapping("/user/{userId}/remove")
    public ResponseEntity<OrderDTO> removeProduct(
            @PathVariable Long userId,
            @RequestParam Long productId
    ) {
        return ResponseEntity.ok(
                orderService.removeProductFromPendingOrder(userId, productId)
        );
    }

    @PostMapping("/user/{userId}/close")
    public ResponseEntity<OrderDTO> closeOrder(
            @PathVariable Long userId,
            @RequestParam String shippingAddress
    ) {
        return ResponseEntity.ok(
                orderService.closePendingOrder(userId, shippingAddress)
        );
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> delete(@PathVariable Long orderId) {
        orderService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }
}