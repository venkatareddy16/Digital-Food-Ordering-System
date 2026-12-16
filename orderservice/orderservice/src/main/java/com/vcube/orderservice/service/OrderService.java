package com.vcube.orderservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.orderservice.client.RestaurantClient;
import com.vcube.orderservice.dto.FoodItem;
import com.vcube.orderservice.dto.OrderResponse;
import com.vcube.orderservice.dto.Restaurant;
import com.vcube.orderservice.entity.Order;
import com.vcube.orderservice.repo.OrderRepo;

@Service
public class OrderService {

	@Autowired
	OrderRepo orderRepo;

	@Autowired
	private RestaurantClient restaurantClient;

	public Order placeOrder(Order order) {
		return orderRepo.save(order);
	}

	public OrderResponse getOrderDetails(Integer id) {
		Order order = orderRepo.findById(id).orElseThrow();

		Restaurant restaurant = restaurantClient.getRestaurant(order.getRestaurantId());

		List<FoodItem> foodItems = restaurantClient.getFoods(order.getRestaurantId());

		FoodItem seleted = foodItems.stream()
				           .filter(f -> f.getId().equals(order.getFoodItemId()))
				           .findFirst()
				           .orElse(null);
		
		OrderResponse or=new OrderResponse();
		or.setCustomerName(order.getCustomerName());
		or.setRestaurant(restaurant);
		or.setFoodItem(seleted);

		return or;
	}

}
