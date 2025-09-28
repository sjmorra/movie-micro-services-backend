package com.movie.pricing_service.dto;

public class BookingPricingRequest {
    private String customerName;
    private String theaterName;
    private String movieName;
    private String movieTime;

    public BookingPricingRequest() {
    }

    public BookingPricingRequest(String customerName, String theaterName, String movieName, String movieTime) {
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
