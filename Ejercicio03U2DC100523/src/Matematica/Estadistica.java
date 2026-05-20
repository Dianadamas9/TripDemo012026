package Matematica;

public class Estadistica {

    private int num1;
    private int num2;

    // Constructor para recibir los datos
    public Estadistica(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    // Método público promedio
    public double promedio() {
        return (num1 + num2) / 2.0;
    }
}
