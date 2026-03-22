package com.sanabel.sanabel_shop.repository;

import com.sanabel.sanabel_shop.model.OrderProduct;
import com.sanabel.sanabel_shop.model.OrderProductKey;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderProductRepository extends JpaRepository<OrderProduct, OrderProductKey> {
    List<OrderProduct> findByIdOrderIdOrderByIdProductIdAsc(Long orderId);}