package com.ejercicio03u2;

public class Operaciones {

    int num1;
    int num2;

    // Constructor
    public Operaciones(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public int suma() {
        return num1 + num2;
    }

    public int resta() {
        return num1 - num2;
    }

    public int multiplicacion() {
        return num1 * num2;
    }

    public double division() {
        return (double) num1 / num2;
    }
}
