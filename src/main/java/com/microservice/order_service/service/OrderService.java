package com.microservice.order_service.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.reactive.function.client.WebClient;

import com.microservice.order_service.dto.OrderProductsDTO;
import com.microservice.order_service.dto.OrderResponseDTO;
import com.microservice.order_service.dto.ProductDTO;
import com.microservice.order_service.entity.OrderProducts;
import com.microservice.order_service.repository.OrderProductRepository;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class OrderService {

	private final OrderProductRepository orderProductRepository;
	private final WebClient.Builder webClient;
	
	
	public Mono<ResponseEntity<OrderResponseDTO>> placeorder(OrderProductsDTO order) {
		return webClient.build()
				.get()
				.uri("http://localhost:8081/products/" + order.getProductId())
				.retrieve()
				.bodyToMono(ProductDTO.class)
				.map(productDTO -> {
					// Save order to database
					OrderProducts orderEntity = new OrderProducts();
					//orderEntity.setUserId(order.getUserId());
					orderEntity.setProductId(order.getProductId());
					orderEntity.setQuantity(order.getQuantity());
					OrderProducts savedOrder = orderProductRepository.save(orderEntity);

					// Build response
					OrderResponseDTO response = new OrderResponseDTO();
					response.setOrderId(savedOrder.getOrderId());
					response.setProductId(productDTO.getProductId());
					response.setPrice(productDTO.getProductPrice());
					response.setQuantity(order.getQuantity());
					response.setTotalPrice(productDTO.getProductPrice() * order.getQuantity());
					response.setProductName(productDTO.getProductName());
					response.setProductType(productDTO.getCategory());

					return ResponseEntity.ok(response);
				});
	}
	
	public Mono<ResponseEntity<List<OrderResponseDTO>>> getAllOrders(){
		List<OrderProducts> orders = orderProductRepository.findAll();

		return Flux.fromIterable(orders)
				.flatMap(order -> webClient.build()
						.get()
						.uri("http://localhost:8081/products/" + order.getProductId())
						.retrieve()
						.bodyToMono(ProductDTO.class)
						.map(productDTO -> {
							OrderResponseDTO response = new OrderResponseDTO();
							response.setOrderId(order.getOrderId());
							response.setProductId(productDTO.getProductId());
							response.setPrice(productDTO.getProductPrice());
							response.setQuantity(order.getQuantity());
							response.setTotalPrice(productDTO.getProductPrice() * order.getQuantity());
							response.setProductName(productDTO.getProductName());
							response.setProductType(productDTO.getCategory());
							return response;
						})
				)
				.collectList()
				.map(ResponseEntity::ok);
	}
	
	public Mono<ResponseEntity<OrderResponseDTO>> getOrderById(Long orderId){
		OrderProducts order = orderProductRepository.findById(orderId).orElseThrow(
				() -> new RuntimeException("Order not found " + orderId)
		);

		return webClient.build()
				.get()
				.uri("http://localhost:8081/products/" + order.getProductId())
				.retrieve()
				.bodyToMono(ProductDTO.class)
				.map(productDTO -> {
					OrderResponseDTO response = new OrderResponseDTO();
					response.setOrderId(order.getOrderId());
					response.setProductId(productDTO.getProductId());
					response.setPrice(productDTO.getProductPrice());
					response.setQuantity(order.getQuantity());
					response.setTotalPrice(productDTO.getProductPrice() * order.getQuantity());
					response.setProductName(productDTO.getProductName());
					response.setProductType(productDTO.getCategory());
					return ResponseEntity.ok(response);
				});
	}
	
}
