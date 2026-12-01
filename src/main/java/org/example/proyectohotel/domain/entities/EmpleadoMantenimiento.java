package org.example.proyectohotel.domain.entities;

import org.example.proyectohotel.domain.enums.EstadoHabitacion;

public class EmpleadoMantenimiento extends Empleado {
    final int BONO_HABITACION_ARREGLADA = 150;
    private int habitacionesArregladas = 0;

    public int getHabitacionesArregladas() {
        return habitacionesArregladas;
    }
    public void setHabitacionesArregladas(int habitacionesArregladas) {
        this.habitacionesArregladas = habitacionesArregladas;
    }

    @Override
    public double calcularBono() {
        //Cada habitacion arreglada equivale a 150 lps.
        return (double) BONO_HABITACION_ARREGLADA * habitacionesArregladas;
    }
    public void arreglarHabitacion(Habitacion h) {
        if (h.getEstado() == EstadoHabitacion.FUERA_DE_SERVICIO) {
            h.marcarComoDisponible();
            habitacionesArregladas += 1;
        }
    }
    public void generarReporte() {}
}
