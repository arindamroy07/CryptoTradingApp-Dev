package com.arindam.cryptoTrading.repository;

import com.arindam.cryptoTrading.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order>findByUserId(Long userId);
}
