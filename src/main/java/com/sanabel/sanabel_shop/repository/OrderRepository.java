package com.sanabel.sanabel_shop.repository;

import com.sanabel.sanabel_shop.model.Order;
import com.sanabel.sanabel_shop.model.User;
import com.sanabel.sanabel_shop.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);

    Optional<Order> findByUserAndStatus(User user, OrderStatus status);
}