package com.microservice.order_service.dto;

import lombok.Data;

@Data
public class OrderProductsDTO {
	private Long userId;
	private Long orderId;
	private Long productId;
	private Long quantity;
}
