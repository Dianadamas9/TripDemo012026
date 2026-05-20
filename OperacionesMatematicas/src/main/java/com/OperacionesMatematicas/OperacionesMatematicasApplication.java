package com.OperacionesMatematicas;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OperacionesMatematicasApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(OperacionesMatematicasApplication.class, args);
	}
	
	@Override
	public void run(String... args) throws Exception {
		String nombre = "Cesar Sanchez";
		System.out.println("Hola mundo, hola: " +nombre);
		
		// Valores de prueba
				int a = 10;
				int b = 5;

				// Operaciones matemáticas básicas
				int suma = a + b;
				int resta = a - b;
				int multiplicacion = a * b;
				int division = a / b;

				System.out.println("Suma: " + a + " + " + b + " = " + suma);
				System.out.println("Resta: " + a + " - " + b + " = " + resta);
				System.out.println("Multiplicación: " + a + " * " + b + " = " + multiplicacion);
				System.out.println("División: " + a + " / " + b + " = " + division);
	}

}
