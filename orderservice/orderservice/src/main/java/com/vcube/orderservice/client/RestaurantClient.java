package com.vcube.orderservice.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.vcube.orderservice.dto.FoodItem;
import com.vcube.orderservice.dto.Restaurant;

@FeignClient(name = "restaurantservice", url = "http://localhost:7777")
public interface RestaurantClient {
   
	@GetMapping("/restaurants/findRestaurant/{id}")
	Restaurant getRestaurant(@PathVariable("id") Integer id);
	
	@GetMapping("/fooditems/findAll/{id}")
	List<FoodItem> getFoods(@PathVariable("id") Integer id);

}
