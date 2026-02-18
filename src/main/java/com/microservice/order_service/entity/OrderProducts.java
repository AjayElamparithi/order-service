package com.microservice.order_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="ORDER_PRODUCTS")
@Data
public class OrderProducts {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="ORDER_ID")
	private Long orderId;
	
	@Column(name="USER_ID")
	private Long userId;
	
	@Column(name="PRODUCT_ID")
	private Long productId;
	
	@Column(name="QUANTITY")
	private Long quantity;
	
	
	
}
