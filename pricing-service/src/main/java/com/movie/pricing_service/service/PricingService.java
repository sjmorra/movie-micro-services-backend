package com.movie.pricing_service.service;

import com.movie.pricing_service.dto.BookingPricingRequest;
import com.movie.pricing_service.dto.PricingResponse;
import org.springframework.stereotype.Service;

@Service
public class PricingService {

    private static final double BASE_PRICE = 12.0;
    private static final double TAX_RATE = 0.08;

    public PricingResponse calculateBookingPrice(BookingPricingRequest request) {
        double basePrice = BASE_PRICE;

        double theaterNameFactor = calculateTheaterNameFactor(request.getTheaterName());
        double movieNameFactor = calculateMovieNameFactor(request.getMovieName());
        double movieTimeFactor = calculateMovieTimeFactor(request.getMovieTime());
        double adjustedPrice = basePrice * theaterNameFactor * movieNameFactor * movieTimeFactor;

        double tax = adjustedPrice * TAX_RATE;

        double totalAmount = adjustedPrice + tax;

        return new PricingResponse(totalAmount);
    }

    private double calculateTheaterNameFactor(String theaterName) {
        if (theaterName == null || theaterName.isEmpty()) {
            return 1.0;
        }

        String lowerType = theaterName.toLowerCase();
        double theaterNameFactor = 1.0;

        if (lowerType.contains("amc")) {
            theaterNameFactor += 0.0;
        }
        if (lowerType.contains("ipic")) {
            theaterNameFactor += 0.5;
        }
        return Math.max(0.0, Math.min(1.5, theaterNameFactor));
    }

    private double calculateMovieNameFactor(String movieName) {
        if (movieName == null || movieName.isEmpty()) {
            return 1.0;
        }

        String lowerType = movieName.toLowerCase();
        double movieNameFactor = 1.0;

        if (lowerType.contains("weapons")) {
            movieNameFactor += 0.0;
        }
        if (lowerType.contains("superman")) {
            movieNameFactor += 0.5;
        }
        return Math.max(0.0, Math.min(1.5, movieNameFactor));
    }

    private double calculateMovieTimeFactor(String movieTime) {
        if (movieTime == null || movieTime.isEmpty()) {
            return 1.0;
        }

        String lowerType = movieTime.toLowerCase();
        double movieTimeFactor = 1.0;

        if (lowerType.contains("matinee")) {
            movieTimeFactor += 0.0;
        }
        if (lowerType.contains("night")) {
            movieTimeFactor += 0.5;
        }
        return Math.max(0.0, Math.min(1.5, movieTimeFactor));
    }
}
