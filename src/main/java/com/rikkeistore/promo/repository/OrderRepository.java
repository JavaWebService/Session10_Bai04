package com.rikkeistore.promo.repository;

import com.rikkeistore.promo.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
