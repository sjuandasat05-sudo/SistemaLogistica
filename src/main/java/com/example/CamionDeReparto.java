package com.example;

public class CamionDeReparto extends Transporte {

    // Atributo propio de la clase CamionDeReparto
    private boolean tieneRefrigeracion;

    // Constructor
    public CamionDeReparto(String idTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion) {
        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    // Getter
    public boolean isTieneRefrigeracion() {
        return tieneRefrigeracion;
    }

    // Setter
    public void setTieneRefrigeracion(boolean tieneRefrigeracion) {
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    // Sobrescritura del método viajar
    @Override
    public void viajar(int distancia) {

        // Validar que la distancia sea mayor a cero
        if (distancia <= 0) {
            System.out.println("La distancia debe ser mayor que 0.");
            return;
        }

        int consumo;

        // Si tiene refrigeración, el consumo es el doble
        if (tieneRefrigeracion) {
            consumo = (distancia / 10) * 2;
        } else {
            consumo = distancia / 10;
        }

        // Verificar si hay suficiente combustible
        if (getCombustible() >= consumo) {
            setCombustible(getCombustible() - consumo);
            System.out.println("Viaje realizado por el camión. Combustible restante: " + getCombustible());
        } else {
            System.out.println("No hay suficiente combustible para realizar el viaje.");
        }
    }
}