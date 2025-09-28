package com.movie.api_gateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
public class FallbackController {

    @RequestMapping("/fallback/bookings")
    public ResponseEntity<Map<String, Object>> bookingServiceFallback() {
        return createFallbackResponse(
                "Booking Service Temporarily Unavailable",
                "We're experiencing high demand. Please try booking again in a few moments.",
                "BOOKING_SERVICE_DOWN"
        );
    }

    @RequestMapping("/fallback/pricing")
    public ResponseEntity<Map<String, Object>> pricingServiceFallback() {
        return createFallbackResponse(
                "Pricing Service Temporarily Unavailable",
                "Unable to calculate booking prices right now. Please try again shortly.",
                "PRICING_SERVICE_DOWN"
        );
    }

    private ResponseEntity<Map<String, Object>> createFallbackResponse(String title, String message, String errorCode) {
        Map<String, Object> response = new HashMap<>();
        response.put("error", true);
        response.put("title", title);
        response.put("message", message);
        response.put("errorCode", errorCode);
        response.put("timestamp", LocalDateTime.now());
        response.put("suggestion", "This is a temporary issue. The service will be restored shortly.");

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }
}
