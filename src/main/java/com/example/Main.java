package com.example;

public class Main {

    public static void main(String[] args) {

        /* =====================================================
           PRUEBA DE LA CLASE TRANSPORTE
        ====================================================== */

        System.out.println("=== PRUEBA TRANSPORTE ===");

        // Crear un objeto de la clase Transporte
        Transporte transporte = new Transporte("T-001", 80, 500);

        // Mostrar datos iniciales
        System.out.println("ID: " + transporte.getIdTransporte());
        System.out.println("Combustible inicial: " + transporte.getCombustible());
        System.out.println("Capacidad de carga: " + transporte.getCapacidadCarga());

        System.out.println("--------------------------");

        // Probar asignación de combustible fuera de rango
        transporte.setCombustible(120); // se ajusta a 100
        System.out.println("Combustible tras asignar 120: " + transporte.getCombustible());

        transporte.setCombustible(-20); // se ajusta a 0
        System.out.println("Combustible tras asignar -20: " + transporte.getCombustible());

        System.out.println("--------------------------");

        // Probar viajes
        transporte.setCombustible(50);
        transporte.viajar(100); // consume 10
        transporte.viajar(300); // consume 30
        transporte.viajar(500); // no alcanza el combustible

        System.out.println("Combustible final del transporte: " + transporte.getCombustible());

        /* =====================================================
           PRUEBA DE LA CLASE CAMION DE REPARTO
        ====================================================== */

        System.out.println("\n=== PRUEBA CAMIÓN DE REPARTO ===");

        // Crear un camión de reparto con refrigeración
        CamionDeReparto camion = new CamionDeReparto("C-100", 60, 1000, true);

        // Realizar viajes
        camion.viajar(50);   // consume 10 (doble consumo)
        camion.viajar(100);  // consume 20

        // Mostrar combustible restante
        System.out.println("Combustible final del camión: " + camion.getCombustible());

        /* =====================================================
           PRUEBA DE LA CLASE BUQUE DE CARGA
        ====================================================== */

        System.out.println("\n=== PRUEBA BUQUE DE CARGA ===");

        // Crear un buque de carga
        BuqueCarga buque = new BuqueCarga("B-500", 90, 5000, 30);

        // El buque llega al puerto
        buque.atracarEnPuerto();

        // Mostrar información completa del buque
        buque.mostrarDatos();
    }
}