package com.microservice.order_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.order_service.dto.OrderProductsDTO;
import com.microservice.order_service.dto.OrderResponseDTO;
import com.microservice.order_service.service.OrderService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

	private final OrderService orderService;

	@PostMapping("/place-order")
	public Mono<ResponseEntity<OrderResponseDTO>> placeOrder(@RequestBody OrderProductsDTO order) {
		return  orderService.placeorder(order);
	}
	
	@GetMapping
	public Mono<ResponseEntity<List<OrderResponseDTO>>> getAllOrders(){
		return orderService.getAllOrders();
	}
	
	 @GetMapping("/{orderId}")
     public Mono<ResponseEntity<OrderResponseDTO>> getOrderById(@PathVariable Long orderId) {
         return orderService.getOrderById(orderId);
     }
	
	
	
}
