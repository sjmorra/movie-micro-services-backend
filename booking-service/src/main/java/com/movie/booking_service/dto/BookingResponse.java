package com.movie.booking_service.dto;

public class BookingResponse {

    private Long bookingId;
    private String customerName;
    private String theaterName;
    private String movieName;
    private String movieTime;
    private double totalPrice;
    private String status;

    public BookingResponse() {
    }

    public BookingResponse(Long bookingId, String customerName, String theaterName, String movieName, String movieTime, double totalPrice, String status) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.theaterName = theaterName;
        this.movieName = movieName;
        this.movieTime = movieTime;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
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

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
