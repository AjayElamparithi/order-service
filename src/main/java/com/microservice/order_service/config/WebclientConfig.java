package com.microservice.order_service.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebclientConfig {
	
	
	public WebClient.Builder webClientBuilder(){
		return WebClient.builder();
	}
	
}
