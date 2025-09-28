package com.movie.booking_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class BookingRequest {

    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotBlank(message = "Theater name is required")
    private String theaterName;

    @NotBlank(message = "Movie Name is required")
    private String movieName;

    @NotBlank(message = "Movie time is required")
    private String movieTime;

    public BookingRequest() {
    }

    public BookingRequest(String customerName, String theaterName, String movieName, String movieTime) {
        this.customerName = customerName;
        this.theaterName = theaterName;
        this.movieName = movieName;
        this.movieTime = movieTime;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getTheaterName() {
        return theaterName;
    }

    public void setTheaterName(String theaterName) {
        this.theaterName = theaterName;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getMovieTime() {
        return movieTime;
    }

    public void setMovieTime(String movieTime) {
        this.movieTime = movieTime;
    }
}
