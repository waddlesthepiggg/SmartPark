package com.example.SmartPark.repository;

import com.example.SmartPark.entity.ParkingLot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ParkingLotRepository extends JpaRepository<ParkingLot, Long> {

    @Query("SELECT p FROM ParkingLot p WHERE p.lotId = ?1")
    ParkingLot findLotById(String lotId);
}
