package com.unida.poo;

public class Main {
    public static void main(String[] args) {
        Pagable emp = new EmpleadoAsalariado("Derlis Caballero", 4500000.0);
        System.out.println("Sueldo liquidado: Gs. " + emp.calcularSueldo());
    }
}
