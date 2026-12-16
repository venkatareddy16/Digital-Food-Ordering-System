package com.vcube.orderservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.orderservice.entity.Order;

public interface OrderRepo extends JpaRepository<Order,Integer>{
  
}
