package com.example;

public class Transporte {

    // Atributos comunes a todos los transportes
    private String idTransporte;
    private double combustible;
    private double capacidadCarga;

    // Constructor
    public Transporte(String idTransporte, double combustible, double capacidadCarga) {
        this.idTransporte = idTransporte;
        setCombustible(combustible);
        setCapacidadCarga(capacidadCarga);
    }

    // Getter y Setter de idTransporte
    public String getIdTransporte() {
        return idTransporte;
    }

    public void setIdTransporte(String idTransporte) {
        this.idTransporte = idTransporte;
    }

    // Getter y Setter de combustible (0 a 100)
    public double getCombustible() {
        return combustible;
    }

    public void setCombustible(double nivel) {
        if (nivel < 0) {
            this.combustible = 0;
        } else if (nivel > 100) {
            this.combustible = 100;
        } else {
            this.combustible = nivel;
        }
    }

    // Getter y Setter de capacidad de carga
    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(double carga) {
        if (carga < 0) {
            System.out.println("Error: la capacidad de carga no puede ser negativa.");
            this.capacidadCarga = 0;
        } else {
            this.capacidadCarga = carga;
        }
    }

    // Método para viajar
    public void viajar(int distancia) {

        // Validar distancia
        if (distancia <= 0) {
            System.out.println("La distancia debe ser mayor que 0.");
            return;
        }

        // Consumo: 1 unidad de combustible cada 10 km
        int consumo = distancia / 10;

        // Verificar combustible disponible
        if (combustible >= consumo) {
            combustible -= consumo;
            System.out.println("Viaje realizado. Combustible restante: " + combustible);
        } else {
            System.out.println("No hay suficiente combustible para realizar el viaje.");
        }
    }
}