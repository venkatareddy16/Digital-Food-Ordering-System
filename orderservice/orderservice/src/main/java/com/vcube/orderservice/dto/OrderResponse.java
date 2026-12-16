package com.vcube.orderservice.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class OrderResponse {
	
	private String customerName;
	private Restaurant restaurant;
	private FoodItem foodItem;
}
