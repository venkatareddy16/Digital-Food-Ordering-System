package com.vcube.orderservice.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class FoodItem {
	private Integer id;
	private String item_name;
	private Double item_price;
	
	private Restaurant rst;

}
