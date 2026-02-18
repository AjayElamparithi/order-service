package com.microservice.order_service.dto;

import lombok.Data;

@Data
public class OrderResponseDTO {
	private Long orderId;
	private Long productId;
	private Long price;
	private Long quantity;
	
	private Long totalPrice;
	private String productName;
	private String productType;
}
