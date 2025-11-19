package com.flightbooking.exception;

public class BookingWithoutPaymentException extends RuntimeException 
{
    public BookingWithoutPaymentException(String message) 
    {
        super(message);
    }
}
