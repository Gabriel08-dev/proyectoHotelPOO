package org.example.proyectohotel.domain.entities;

import java.util.ArrayList;

public class EmpleadoMantenimiento extends Empleado {
    final int BONO_HABITACION_ARREGLADA = 100;
    private int habitacionesArregladas;
    @Override
    public double calcularBono() {
        //Cada habitacion arreglada equivale a 150 lps.
        return (double) BONO_HABITACION_ARREGLADA * habitacionesArregladas;
    }
    public void arreglarHabitacion(ArrayList<Habitacion> habitaciones) {
        for (Habitacion habitacion : habitaciones) {
            System.out.println("Habitaciones En Mal Estado");
            if (habitacion.getEstaEnMalEstado()) {
                System.out.println(habitacion);
            }
        }
        int opcion = 0;
        System.out.println("Seleccione el id la habitacion en mal estado para arreglar");
        habitaciones.get(opcion).setEstaEnMalEstado(false);
        habitacionesArregladas += 1;
    }
    public void generarReporte() {}
}
