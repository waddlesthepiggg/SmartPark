package com.example.SmartPark.controller;

import com.example.SmartPark.entity.ParkingLot;
import com.example.SmartPark.entity.Vehicle;
import com.example.SmartPark.exception.ParkingLotFullException;
import com.example.SmartPark.service.ParkingLotService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class PMSController {

    ParkingLotService parkingLotService;

    public PMSController(ParkingLotService parkingLotService) {
        this.parkingLotService = parkingLotService;
    }

    @PostMapping("/parking-lots")
    public ResponseEntity<Object> registerParkingLot(@RequestBody ParkingLot parkingLot) {
        parkingLotService.registerParkingLot(parkingLot);
        return new ResponseEntity<>("New parking lot registered.", HttpStatus.CREATED);
    }
    @PostMapping("/vehicles")
    public ResponseEntity<Object> registerVehicle(@RequestBody Vehicle vehicle) {
        parkingLotService.registerVehicle(vehicle);
        return new ResponseEntity<>("Vehicle registered in database.", HttpStatus.CREATED);
    }
    @ExceptionHandler(value = ParkingLotFullException.class)
    @PostMapping("/parking-lots/{lotId}/check-in")
    public ResponseEntity<Object> checkInParkingLot(@PathVariable String lotId, @RequestBody String licensePlate) {
        return parkingLotService.checkInParkingLot(lotId, licensePlate);
    }
    @PostMapping("/parking-lots/{lotId}/check-out")
    public ResponseEntity<Object> checkOutParkingLot(@PathVariable String lotId, @RequestBody String licensePlate) {
        return parkingLotService.checkOutParkingLot(lotId, licensePlate);
    }
    @GetMapping("/parking-lots/{lotId}/occupancy")
    public ResponseEntity<Object> viewOccupancy(@PathVariable String lotId, @RequestBody String licensePlate) {
        parkingLotService.viewLotOccupancy(lotId);
        return new ResponseEntity<>("Parking Lot is open. The current occupied slots is " + parkingLotService.viewLotOccupancy(lotId), HttpStatus.OK);

    }
    @GetMapping("/parking-lots/{lotId}/vehicles")
    public ResponseEntity<Object> vehiclesParkedInLot(@PathVariable String lotId) {
        return new ResponseEntity<>(parkingLotService.viewVehiclesInLot(lotId), HttpStatus.OK);
    }

}
