package com.vcube.orderservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.orderservice.dto.OrderResponse;
import com.vcube.orderservice.entity.Order;
import com.vcube.orderservice.service.OrderService;

@RestController
@RequestMapping("/orders")

public class OrderController {

	@Autowired
	OrderService oser;
	
	// Place a new order
    @PostMapping("/place")
    public ResponseEntity<Order> placeOrder(@RequestBody Order order) {
        return ResponseEntity.status(HttpStatus.CREATED).body(oser.placeOrder(order));
    }

    // Get order details by ID
    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderDetails(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(oser.getOrderDetails(id));
    }
	
}
