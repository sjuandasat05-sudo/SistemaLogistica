package com.example;

public class BuqueCarga extends Transporte {

    // Atributo propio del buque
    private int cantidadContenedores;

    // Constructor
    public BuqueCarga(String idTransporte, double combustible, double capacidadCarga, int cantidadContenedores) {
        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }

    // Getter
    public int getCantidadContenedores() {
        return cantidadContenedores;
    }

    // Setter con validación
    public void setCantidadContenedores(int cantidadContenedores) {
        if (cantidadContenedores < 0) {
            System.out.println("Error: la cantidad de contenedores no puede ser negativa.");
        } else {
            this.cantidadContenedores = cantidadContenedores;
        }
    }

    // Método propio del buque
    public void atracarEnPuerto() {
        System.out.println("El buque con ID " + getIdTransporte() + " está listo para descargar.");
    }

    // Método para mostrar información del buque
    public void mostrarDatos() {
        System.out.println("----- DATOS DEL BUQUE DE CARGA -----");
        System.out.println("ID Transporte: " + getIdTransporte());
        System.out.println("Combustible: " + getCombustible());
        System.out.println("Capacidad de carga: " + getCapacidadCarga());
        System.out.println("Cantidad de contenedores: " + cantidadContenedores);

        // Cálculo simple del costo del viaje
        double costoViaje = cantidadContenedores * 100;
        System.out.println("Costo del viaje: USD " + costoViaje);
    }
}