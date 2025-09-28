package com.movie.pricing_service.controller;

import com.movie.pricing_service.dto.BookingPricingRequest;
import com.movie.pricing_service.dto.PricingResponse;
import com.movie.pricing_service.service.PricingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/pricing")
@Validated
public class PricingController {

    private final PricingService pricingService;

    @Autowired
    public PricingController(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @PostMapping("/calculate")
    public ResponseEntity<PricingResponse> calculateBookingPrice(@Valid @RequestBody BookingPricingRequest request) {
        try{
            PricingResponse response = pricingService.calculateBookingPrice(request);
            return ResponseEntity.ok(response);
        } catch (Exception e){
            System.out.println("Error calculating price: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Pricing Service is running!");
    }
}

