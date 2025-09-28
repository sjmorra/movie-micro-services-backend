package com.movie.booking_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;

@SpringBootApplication
public class BookingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookingServiceApplication.class, args);

		System.out.println("""
            
            ╔════════════════════════════════════════════════════════════════╗
            ║                      ORDER SERVICE STARTED                     ║
            ║                                                                ║
            ║  📝 Handles booking creation and management                    ║
            ║  🔗 Communicates with Pricing service                          ║
            ║  💾 Uses in-memory storage for simplicity                      ║
            ║                                                                ║
            ║  Available at: http://localhost:8081/api/bookings              ║
            ╚════════════════════════════════════════════════════════════════╝
            """);
	}

	@Bean
	@LoadBalanced // Enables service discovery - uses service names like "pricing-service" instead of hardcoded URLs
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}
}

