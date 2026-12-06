package com.flowershop.orderservice.repository;

import com.flowershop.orderservice.entity.OrderAccessory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderAccessoryRepository extends JpaRepository<OrderAccessory, Long> {
}
