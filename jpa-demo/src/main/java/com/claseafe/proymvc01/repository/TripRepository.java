package com.claseafe.proymvc01.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.claseafe.proymvc01.model.Trip;

public interface TripRepository extends JpaRepository<Trip, Integer> {

    List<Trip> findByEstatus(String estatus);
    
    List<Trip> findByDestacado(int destacado);

    List<Trip> findByCostoBetween(double min, double max);

}