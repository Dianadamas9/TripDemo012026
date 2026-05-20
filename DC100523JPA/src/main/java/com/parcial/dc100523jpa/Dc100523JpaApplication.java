package com.parcial.dc100523jpa;

import com.parcial.dc100523jpa.model.*;
import com.parcial.dc100523jpa.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class Dc100523JpaApplication implements CommandLineRunner {

    @Autowired
    private CarreraRepository carreraRepo;

    @Autowired
    private AlumnoRepository alumnoRepo;

    public static void main(String[] args) {
        SpringApplication.run(Dc100523JpaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        test();
        guardarCarreras();
        guardarAlumnos();
        recuperarAlumno();
        modificarAlumno();
        eliminarAlumno();
    }

    // ===== TEST =====
    private void test() {
        System.out.println("Conexión JPA OK");
    }

    // ===== GUARDAR CARRERAS =====
    private void guardarCarreras() {
        Carrera c1 = new Carrera();
        c1.setNombre("Ingeniería en Sistemas");

        Carrera c2 = new Carrera();
        c2.setNombre("Arquitectura");

        Carrera c3 = new Carrera();
        c3.setNombre("Medicina");

        carreraRepo.saveAll(List.of(c1, c2, c3));
        System.out.println("Carreras guardadas");
    }

    // ===== GUARDAR ALUMNOS =====
    private void guardarAlumnos() {
        Carrera carrera = carreraRepo.findAll().get(0);

        Alumno a1 = new Alumno();
        a1.setCarnet("JP100458");
        a1.setNombre("Juan");
        a1.setApellido("Perez");
        a1.setEstado(1);
        a1.setCarrera(carrera);

        Alumno a2 = new Alumno();
        a2.setCarnet("ML100741");
        a2.setNombre("Maria");
        a2.setApellido("Lopez");
        a2.setEstado(1);
        a2.setCarrera(carrera);

        Alumno a3 = new Alumno();
        a3.setCarnet("CR100602");
        a3.setNombre("Carlos");
        a3.setApellido("Ramirez");
        a3.setEstado(1);
        a3.setCarrera(carrera);

        alumnoRepo.saveAll(List.of(a1, a2, a3));
        System.out.println("Alumnos guardados");
    }

    // ===== RECUPERAR =====
    private void recuperarAlumno() {
        alumnoRepo.findByCarnet("JP100458").ifPresent(a -> {
            System.out.println("Alumno: " + a.getNombre() + " " + a.getApellido());
            System.out.println("Carrera: " + a.getCarrera().getNombre());
        });
    }

    // ===== MODIFICAR =====
    private void modificarAlumno() {
        alumnoRepo.findByCarnet("JP100458").ifPresent(a -> {
            a.setNombre("Diana");
            a.setApellido("Damas");
            alumnoRepo.save(a);
            System.out.println("Alumno modificado");
        });
    }

    // ===== ELIMINAR =====
    private void eliminarAlumno() {
        alumnoRepo.findByCarnet("CR100602").ifPresent(a -> {
            alumnoRepo.delete(a);
            System.out.println("Alumno eliminado");
        });
    }
}