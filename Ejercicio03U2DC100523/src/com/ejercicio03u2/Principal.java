package com.ejercicio03u2;

import java.util.Scanner;

import Matematica.OperacionesMatematicas;



public class Principal extends OperacionesMatematicas {

    public static void main(String[] args) {
    	
    	// EJERCICIO 1 - CAST IMPLÍCITO

    	byte b = 10;
    	short s = b;   // byte → short
    	int i = s;     // short → int
    	long l = i;    // int → long
    	float f = l;   // long → float
    	double d = f;  // float → double

    	char c = 'A';
    	int ascii = c; // char → int

    	System.out.println("CAST IMPLÍCITO");
    	System.out.println("byte a short: " + s);
    	System.out.println("short a int: " + i);
    	System.out.println("int a long: " + l);
    	System.out.println("long a float: " + f);
    	System.out.println("float a double: " + d);
    	System.out.println("char a int (ASCII): " + ascii);

    	// ========================================
    	// EJERCICIO 2 - CAST EXPLÍCITO
    	// ========================================

    	double d2 = 9.75;
    	float f2 = (float) d2;     // double → float
    	long l2 = (long) f2;      // float → long
    	int i2 = (int) l2;        // long → int
    	short s2 = (short) i2;    // int → short
    	byte b2 = (byte) s2;      // short → byte

    	int ascii2 = 66;
    	char c2 = (char) ascii2;  // int → char

    	System.out.println("\nCAST EXPLÍCITO");
    	System.out.println("double a float: " + f2);
    	System.out.println("float a long: " + l2);
    	System.out.println("long a int: " + i2);
    	System.out.println("int a short: " + s2);
    	System.out.println("short a byte: " + b2);
    	System.out.println("int a char: " + c2);

    	// ========================================
    	// EJERCICIO 3 - DATOS PERSONALES Y CARACTERES
    	// ========================================

    	Scanner sc = new Scanner(System.in);

    	System.out.print("Ingrese su nombre: ");
    	String nombre = sc.nextLine();

    	System.out.print("Ingrese su apellido: ");
    	String apellido = sc.nextLine();

    	System.out.print("Ingrese su dirección: ");
    	String direccion = sc.nextLine();

    	int cantNombre = nombre.length();
    	int cantApellido = apellido.length();
    	int cantDireccion = direccion.length();

    	System.out.println("\nRESULTADOS");
    	System.out.println("Sus nombres tienen: " + cantNombre + " caracteres");
    	System.out.println("Sus apellidos tienen: " + cantApellido + " caracteres");
    	System.out.println("Su dirección tiene: " + cantDireccion + " caracteres");
    	
    	// ========================================
    	// EJERCICIO 4 - ARREGLO, SUMA Y PROMEDIO
    	// ========================================

    	int[] datos = {100, 200, 150, 45, 50, 5, 40, 4, 25};

    	int suma = 0;

    	for (int j = 0; j < datos.length; j++) {
    	    suma += datos[j];
    	}

    	double promedio = (double) suma / datos.length;

    	System.out.println("\nRESULTADOS EJERCICIO 4");
    	System.out.println("Promedio de datos: " + promedio);
    	System.out.println("Suma de datos: " + suma);

    	// ========================================
    	// EJERCICIO 5 - ARREGLO DE STRING EN MAYÚSCULAS
    	// ========================================

    	String[] palabras = {"hola", "buenos", "dias"};

    	String mensaje = "Saludos: ";

    	for (int k = 0; k < palabras.length; k++) {
    	    mensaje += palabras[k].toUpperCase() + " ";
    	}

    	System.out.println("\n" + mensaje.trim());

    	// ========================================
    	// EJERCICIO 6 - OBJETO OPERACIONES CON CONSTRUCTOR
    	// ========================================

    	Operaciones op = new Operaciones(20, 5);

    	System.out.println("\nRESULTADOS EJERCICIO 6");
    	System.out.println("La suma es: " + op.suma());
    	System.out.println("La resta es: " + op.resta());
    	System.out.println("La multiplicación es: " + op.multiplicacion());
    	System.out.println("La división es: " + op.division());
    	
    	// ========================================
    	// EJERCICIO 7 - OPERACIONES MATEMÁTICAS
    	// ========================================

    	int n1 = solicitarDato(1);
    	int n2 = solicitarDato(2);

    	Principal p = new Principal();

    	System.out.println("\nRESULTADOS EJERCICIO 7");
    	System.out.println("La suma es: " + p.suma(n1, n2));
    	System.out.println("La resta es: " + p.resta(n1, n2));
    	System.out.println("La multiplicación es: " + p.multiplicacion(n1, n2));
    	System.out.println("La división es: " + p.division(n1, n2));

    	// ========================================
    	// EJERCICIO 8 - ESTADÍSTICA (PROMEDIO)
    	// ========================================

    	Matematica.Estadistica est = new Matematica.Estadistica(n1, n2);

    	System.out.println("\nRESULTADO EJERCICIO 8");
    	System.out.println("El promedio es: " + est.promedio());  	
    	
    }
    
    
    public static int solicitarDato(int numero) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el número " + numero + ": ");
        return sc.nextInt();
    }

}
