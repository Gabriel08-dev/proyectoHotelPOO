package org.example.proyectohotel.domain.entities;

import org.example.proyectohotel.domain.enums.EstadoHabitacion;

public class EmpleadoAseo extends Empleado{
    final int BONO_POR_HABITACION = 100 ;
    private int habitacionesLimpiadas;
    @Override
    public double calcularBono() {
        //El bono sera calculado de la siguiente manera:
        //Cada Habitacion Limpiada Equivale a 100 lps.
        return (double) BONO_POR_HABITACION * habitacionesLimpiadas;
    }
    public void asearHabitacion(Habitacion h) {
        if (h.getEstado() == EstadoHabitacion.SUCIA) {
            h.marcarComoDisponible();
            habitacionesLimpiadas += 1;
        }
    }

    public int getHabitacionesLimpiadas() {
        return habitacionesLimpiadas;
    }

    public void setHabitacionesLimpiadas(int habitacionesLimpiadas) {
        this.habitacionesLimpiadas = habitacionesLimpiadas;
    }
}
