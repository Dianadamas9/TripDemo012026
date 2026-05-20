package com.parcial.dc100523jpa.repository;

import com.parcial.dc100523jpa.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlumnoRepository extends JpaRepository<Alumno, Integer> {

    Optional<Alumno> findByCarnet(String carnet);
}