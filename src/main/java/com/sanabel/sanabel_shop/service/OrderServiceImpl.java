package com.sanabel.sanabel_shop.service;

import com.sanabel.sanabel_shop.dto.OrderDTO;
import com.sanabel.sanabel_shop.exception.*;
import com.sanabel.sanabel_shop.model.*;
import com.sanabel.sanabel_shop.repository.OrderRepository;
import com.sanabel.sanabel_shop.repository.ProductRepository;
import com.sanabel.sanabel_shop.repository.UserRepository;
import com.sanabel.sanabel_shop.repository.mapper.OrderMapper;
import com.sanabel.sanabel_shop.util.PriceCalculator;
import com.sanabel.sanabel_shop.util.ValidationUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    public OrderServiceImpl(OrderRepository orderRepository,
                            UserRepository userRepository,
                            ProductRepository productRepository,
                            OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderMapper = orderMapper;
    }

    private User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }


    @Override
    public OrderDTO getOrderById(Long id) {
        ValidationUtils.validateId(id, "Order ID");

        return orderRepository.findById(id)
                .map(orderMapper::toDTO)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    @Override
    public List<OrderDTO> getOrdersByUserId(Long userId) {

        User user = getUser(userId);

        return orderRepository.findByUser(user)
                .stream()
                .sorted(Comparator.comparing(Order::getOrderDate).reversed())
                .map(orderMapper::toDTO)
                .toList();
    }

    @Override
    public OrderDTO getPendingOrderByUserId(Long userId) {

        User user = getUser(userId);

        return orderRepository.findByUserAndStatus(user, OrderStatus.TEMP)
                .map(orderMapper::toDTO)
                .orElseThrow(() -> new OrderNotFoundException("No pending order"));
    }

    @Override
    public OrderDTO addProductToPendingOrder(Long userId,
                                             Long productId,
                                             int quantity,
                                             SpicinessLevel spicinessLevel) {

        ValidationUtils.validateId(userId, "User ID");
        ValidationUtils.validateId(productId, "Product ID");

        User user = getUser(userId);
        Product product = getProduct(productId);

        if (product.getStock() < quantity) {
            throw new ProductOutOfStockException("Not enough stock");
        }

        Order order = orderRepository.findByUserAndStatus(user, OrderStatus.TEMP)
                .orElseGet(() -> {
                    Order newOrder = new Order();
                    newOrder.setUser(user);
                    newOrder.setStatus(OrderStatus.TEMP);
                    newOrder.setOrderDate(LocalDateTime.now());
                    newOrder.setOrderProducts(new ArrayList<>());
                    return orderRepository.save(newOrder);
                });

        Optional<OrderProduct> existing = order.getOrderProducts()
                .stream()
                .filter(op -> op.getProduct().getId().equals(productId))
                .findFirst();

        if (existing.isPresent()) {

            OrderProduct op = existing.get();

            int newQuantity = op.getQuantity() + quantity;

            if (product.getStock() < newQuantity) {
                throw new ProductOutOfStockException("Not enough stock");
            }

            op.setQuantity(newQuantity);
            op.setPriceAtOrder(product.getProductPrice());

        } else {

            OrderProduct op = new OrderProduct();
            op.setOrder(order);
            op.setProduct(product);
            op.setQuantity(quantity);
            op.setSpicinessLevel(spicinessLevel != null ? spicinessLevel : SpicinessLevel.MILD);


            op.setPriceAtOrder(product.getProductPrice());

            order.getOrderProducts().add(op);
        }


        product.setStock(product.getStock() - quantity);
        productRepository.save(product);

        order.setTotalPrice(PriceCalculator.calculateTotal(order));

        return orderMapper.toDTO(orderRepository.save(order));
    }

    @Override
    public OrderDTO removeProductFromPendingOrder(Long userId, Long productId) {

        User user = getUser(userId);

        Order order = orderRepository.findByUserAndStatus(user, OrderStatus.TEMP)
                .orElseThrow(() -> new OrderNotFoundException("No pending order"));

        OrderProduct op = order.getOrderProducts()
                .stream()
                .filter(p -> p.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException(productId));

        Product product = op.getProduct();

        product.setStock(product.getStock() + op.getQuantity());
        productRepository.save(product);

        order.getOrderProducts().remove(op);

        if (order.getOrderProducts().isEmpty()) {
            orderRepository.delete(order);
            throw new OrderNotFoundException("Order deleted because it became empty");
        }

        order.setTotalPrice(PriceCalculator.calculateTotal(order));

        return orderMapper.toDTO(orderRepository.save(order));
    }

    @Override
    public OrderDTO closePendingOrder(Long userId, String shippingAddress) {

        ValidationUtils.validateNotBlank(shippingAddress, "Shipping address");

        User user = getUser(userId);

        Order order = orderRepository.findByUserAndStatus(user, OrderStatus.TEMP)
                .orElseThrow(() -> new OrderNotFoundException("No pending order"));

        if (order.getOrderProducts().isEmpty()) {
            throw new BadRequestException("Order is empty");
        }

        order.setShippingAddress(shippingAddress);
        order.setStatus(OrderStatus.CLOSE);

        order.setTotalPrice(PriceCalculator.calculateTotal(order));

        return orderMapper.toDTO(orderRepository.save(order));
    }

    @Override
    public void deleteOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        order.getOrderProducts().forEach(op -> {
            Product product = op.getProduct();
            product.setStock(product.getStock() + op.getQuantity());
            productRepository.save(product);
        });

        orderRepository.delete(order);
    }
}