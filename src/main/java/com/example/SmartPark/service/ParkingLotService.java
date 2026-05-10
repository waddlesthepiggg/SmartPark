package com.example.SmartPark.service;

import com.example.SmartPark.entity.ParkingLot;
import com.example.SmartPark.entity.Vehicle;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

public interface ParkingLotService {
    void registerParkingLot(ParkingLot parkingLot);
    void registerVehicle(Vehicle vehicle);
    ResponseEntity checkInParkingLot(String lotId, String licensePlate);
    ResponseEntity checkOutParkingLot(String lotId, String licensePlate);
    Integer viewLotOccupancy(String lotId);
    ParkingLot viewVehiclesInLot(String lotId);
}
