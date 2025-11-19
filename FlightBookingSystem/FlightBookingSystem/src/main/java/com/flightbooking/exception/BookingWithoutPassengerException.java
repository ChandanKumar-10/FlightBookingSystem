package com.flightbooking.exception;

public class BookingWithoutPassengerException extends RuntimeException 
{
    public BookingWithoutPassengerException(String message) 
    {
        super(message);
    }
}
