package com.movie.booking_service.service;

import com.movie.booking_service.dto.BookingPricingRequest;
import com.movie.booking_service.dto.BookingRequest;
import com.movie.booking_service.dto.BookingResponse;
import com.movie.booking_service.dto.PricingResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestClientException;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookingService {

    private final RestTemplate restTemplate;
    private final Map<Long, BookingResponse> bookings = new ConcurrentHashMap<>();
    private final AtomicLong bookingIdCounter = new AtomicLong();

    @Value("http://pricing-service/api/pricing/calculate")
    private String pricingServiceUrl;

    @Autowired
    public BookingService(RestTemplate restTemplate) {this.restTemplate = restTemplate;}

    public BookingResponse createBooking(BookingRequest request) {
        Long bookingId = bookingIdCounter.getAndIncrement();

        BookingPricingRequest pricingRequest = new BookingPricingRequest();
        pricingRequest.setCustomerName(request.getCustomerName());
        pricingRequest.setTheaterName(request.getTheaterName());
        pricingRequest.setMovieName(request.getMovieName());
        pricingRequest.setMovieTime(request.getMovieTime());

        PricingResponse pricingResponse = null;
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<BookingPricingRequest> entity = new HttpEntity<>(pricingRequest, headers);
            ResponseEntity<PricingResponse> response = restTemplate.postForEntity(pricingServiceUrl, entity, PricingResponse.class);
            pricingResponse = response.getBody();
        } catch (RestClientException e) {
            System.out.println("Pricing service unavailable" + e.getMessage());
        }

        String status = pricingResponse != null ? "CONFIRMED" : "PRICING_PENDING";
        double totalAmount = pricingResponse != null ? pricingResponse.getTotalAmount() : 0.0;

        BookingResponse bookingResponse = new BookingResponse(
                bookingId,
                request.getCustomerName(),
                request.getTheaterName(),
                request.getMovieName(),
                request.getMovieTime(),
                totalAmount,
                status
        );

        bookings.put(bookingId, bookingResponse);
        return bookingResponse;

    }

}
