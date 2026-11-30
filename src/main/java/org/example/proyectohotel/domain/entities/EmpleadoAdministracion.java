package org.example.proyectohotel.domain.entities;
import org.example.proyectohotel.domain.enums.EstadoHabitacion;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class EmpleadoAdministracion extends Empleado {
    private final double MULTA_POR_NOCHE_EXCEDIDA = 500;
    @Override
    public double calcularBono() {
        //Reciben un bono mensual de 1000 exactos
        return 1000.00;
    }
    public Reservacion realizarReservacion(int id, LocalDate checkIn, LocalDate checkOut, Huesped huesped, Habitacion h) {
        if (h.getEstado() != EstadoHabitacion.DISPONIBLE) {
            return null;
        }
        Reservacion reserva = new Reservacion();
        reserva.setHabitacion(h);
        reserva.setHuesped(huesped);
        reserva.setHotel(getHotel());
        reserva.setCheckIn(checkIn);
        reserva.setCheckOut(checkOut);
        reserva.setId(id);
        reserva.setNochesReservadas((int)ChronoUnit.DAYS.between(checkIn, checkOut));
        return reserva;
    }
    public Estadia registarCheckInHuesped(int id, Reservacion reserva) {
        Estadia estadia = new Estadia();
        estadia.setHuesped(reserva.getHuesped());
        estadia.setCheckIn(LocalDate.now());
        estadia.setHabitacion(reserva.getHabitacion());
        estadia.setId(id);
        estadia.setHotel(reserva.getHotel());
        estadia.setReserva(reserva);
        estadia.getHabitacion().marcarComoOcupada();
        return estadia;
    }
    public Estadia registrarCheckOutHuesped(Estadia estadia) {
        double multas = 0;
        estadia.setCheckOut(LocalDate.now());
        estadia.setTotalNoches((int)ChronoUnit.DAYS.between(estadia.getCheckIn(), estadia.getCheckOut()));
        estadia.setExcedioReserva(estadia.getReserva().getNochesReservadas() < estadia.getTotalNoches());
        if (estadia.isExcedioReserva()) {
            int nochesExcedidas = estadia.getTotalNoches() - estadia.getReserva().getNochesReservadas();
            //La Multa corresponde a 500 lps por noche excedida
            multas = nochesExcedidas * MULTA_POR_NOCHE_EXCEDIDA;
        }
        estadia.setMultas(multas);
        estadia.getHabitacion().marcarComoSucia();
        return estadia;
    }
    public Factura generarFactura(int id, Estadia e, double descuentos, String rtn) {
        Factura factura = new Factura();
        factura.setCheckIn(e.getCheckIn());
        factura.setCheckOut(e.getCheckOut());
        factura.setCliente(e.getHuesped().getNombre());
        factura.setDescuentos(descuentos);
        factura.setId(id);
        factura.setTotalNoches(e.getTotalNoches());
        factura.setPrecioNoche(e.getHabitacion().getPrecioNoche());
        factura.setSubTotal(factura.calcularSubtotal());
        factura.setImpuestos(factura.calcularImpuestos());
        factura.setRtn(rtn);
        factura.setMultas(e.getMultas());
        factura.setTotal(factura.calcularTotal());
        return factura;
    }
}
