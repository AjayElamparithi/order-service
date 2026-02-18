package com.microservice.order_service.dto;

import lombok.Data;

@Data
public class ProductDTO {
	
	private Long productId;
	private Long productPrice;
	private String productName;
	private String category;
	
}
