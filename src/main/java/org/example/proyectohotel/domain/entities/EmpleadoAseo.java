package org.example.proyectohotel.domain.entities;

import java.util.ArrayList;

public class EmpleadoAseo extends Empleado{
    final int BONO_POR_HABITACION = 100 ;
    private int habitacionesLimpiadas;
    @Override
    public double calcularBono() {
        //El bono sera calculado de la siguiente manera:
        //Cada Habitacion Limpiada Equivale a 100 lps.
        return (double) BONO_POR_HABITACION * habitacionesLimpiadas;
    }
    public void asearHabitacion(ArrayList<Habitacion> habitaciones) {
        for (Habitacion habitacion : habitaciones) {
            System.out.println("Habitaciones En Mal Estado");
            if (!habitacion.getEstaLimpia()) {
                System.out.println(habitacion);
            }
        }
        int opcion = 0;
        System.out.println("Seleccione el id la habitacion para limpiar");
        habitaciones.get(opcion).setEstaLimpia(true);
        habitacionesLimpiadas += 1;
    }
}
