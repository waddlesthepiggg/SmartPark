package com.example.SmartPark.exception;

public class ParkingLotFullException extends RuntimeException{
    public ParkingLotFullException(String message) {
        super(message);
    }
}
