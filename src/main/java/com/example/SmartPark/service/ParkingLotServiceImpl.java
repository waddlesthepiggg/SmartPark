package com.example.SmartPark.service;

import com.example.SmartPark.entity.ParkingLot;
import com.example.SmartPark.entity.Vehicle;
import com.example.SmartPark.exception.ParkingLotFullException;
import com.example.SmartPark.repository.ParkingLotRepository;
import com.example.SmartPark.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class ParkingLotServiceImpl implements ParkingLotService{
    private ParkingLotRepository parkingLotRepository;

    private VehicleRepository vehicleRepository;

    public ParkingLotServiceImpl(ParkingLotRepository parkingLotRepository, VehicleRepository vehicleRepository) {
        this.parkingLotRepository = parkingLotRepository;
        this.vehicleRepository = vehicleRepository;
    }

    public void registerParkingLot(ParkingLot newParkingLot) {
        parkingLotRepository.save(newParkingLot);
    }

    public void registerVehicle(Vehicle vehicle) {
        vehicleRepository.save(vehicle);
    }
    public ResponseEntity checkInParkingLot(String lotId, String licensePlate) {
        ParkingLot parkingLot = parkingLotRepository.findLotById(lotId);
        String trimmedPlate = licensePlate.trim();
        Vehicle vehicle = vehicleRepository.findVehicleByLicensePlate(trimmedPlate);
        int occupied = parkingLot.getOccupiedSpaces();
        int capacity = parkingLot.getCapacity();
        if (occupied <= capacity ) {
            vehicle.setParkingLot(parkingLot);
            parkingLot.setOccupiedSpaces(occupied+1);
            parkingLotRepository.save(parkingLot);
            return new ResponseEntity<>("Check-in successful.", HttpStatus.OK);
        } else {
            throw new ParkingLotFullException("Parking Lot is full. Please try other parking lots");
        }

    }
    public ResponseEntity checkOutParkingLot(String lotId, String licensePlate) {
        ParkingLot parkingLot = parkingLotRepository.findLotById(lotId);
        String trimmedPlate = licensePlate.trim();
        Vehicle vehicle = vehicleRepository.findVehicleByLicensePlate(trimmedPlate);
        int occupied = parkingLot.getOccupiedSpaces();
        vehicle.setParkingLot(null);
        parkingLot.setOccupiedSpaces(occupied-1);
        vehicleRepository.save(vehicle);
        parkingLotRepository.save(parkingLot);
        return new ResponseEntity("Check-out successful", HttpStatus.OK);
    }
    //Viewing current occupancy and availability of a parking lot
    public Integer viewLotOccupancy(String lotId) {
        ParkingLot parkingLot = parkingLotRepository.findLotById(lotId);
        int occupied = parkingLot.getOccupiedSpaces();
        Integer occupiedInt = occupied;
        return occupiedInt;

    }
    public ParkingLot viewVehiclesInLot(String lotId) {
        ParkingLot parkingLot = parkingLotRepository.findLotById(lotId);
        // Set<Vehicle> vehicles = parkingLot.getVehicles();
        return parkingLot;
    }
}
