package org.example.proyectohotel.domain.entities;
import java.time.LocalDate;
import java.util.ArrayList;

public class EmpleadoAdministracion extends Empleado {
    private final double MULTA_POR_NOCHE_EXCEDIDA = 500;
    @Override
    public double calcularBono() {
        //Reciben un bono mensual de 1000 exactos
        return 1000.00;
    }
    public void realizarReservacion(int id, LocalDate checkIn, LocalDate checkOut, int nr) {
        ArrayList<Habitacion> habitacionesDisponibles = new ArrayList<Habitacion>();
        for (int i=0; i<getHotel().getHabitaciones().size(); i++) {
            if(getHotel().getHabitaciones().get(i).getEstaDisponible()) {
                habitacionesDisponibles.add(getHotel().getHabitaciones().get(i));
            }
        }
        int opcion = 0;
        Reservacion reserva = new Reservacion();
        reserva.setHotel(getHotel());
        reserva.setCheckIn(checkIn);
        reserva.setCheckOut(checkOut);
        reserva.setId(id);
        reserva.setNochesReservadas(nr);
        reserva.setHabitacion(habitacionesDisponibles.get(opcion));
    }
    public void registarCheckInHuesped(int id, Habitacion habitacion, Huesped huesped) {
        Estadia estadia = new Estadia();
        estadia.setHuesped(huesped);
        estadia.setCheckIn(LocalDate.now());
        estadia.setHabitacion(habitacion);
        estadia.setId(id);
        estadia.setHotel(getHotel());
    }
    public void registrarCheckOutHuesped(Reservacion reserva, Estadia estadia, int tn) {
        double multas = 0;
        estadia.setCheckOut(LocalDate.now());
        estadia.setTotalNoches(tn);
        estadia.setExcedioReserva(reserva.getNochesReservadas() < estadia.getTotalNoches());
        if (estadia.isExcedioReserva()) {
            int nochesExcedidas = estadia.getTotalNoches() - reserva.getNochesReservadas();
            //La Multa corresponde a 500 lps por noche excedida
            multas = nochesExcedidas * MULTA_POR_NOCHE_EXCEDIDA;
        }
        estadia.setMultas(multas);
    }
    public void generarFactura(int id, Estadia e, double descuentos, double impuestos, String rtn) {
        Factura factura = new Factura();
        factura.setCheckIn(e.getCheckIn().toString());
        factura.setCheckOut(e.getCheckOut().toString());
        factura.setCliente(e.getHuesped().toString());
        factura.setDescuentos(descuentos);
        factura.setId(id);
        factura.setImpuestos(impuestos);
        factura.setPrecioNoche(e.getHabitacion().getPrecioNoche());
        factura.setRtn(rtn);
        factura.setTotalNoches(e.getTotalNoches());
        factura.setMultas(e.getMultas());
        double total = ((factura.getPrecioNoche() * factura.getTotalNoches()) + impuestos) - descuentos + factura.getMultas();
        factura.setTotal(total);
    }
}
