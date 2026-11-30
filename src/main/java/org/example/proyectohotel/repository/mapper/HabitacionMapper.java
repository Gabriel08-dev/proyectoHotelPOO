package org.example.proyectohotel.repository.mapper;
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.enums.EstadoHabitacion;
import org.example.proyectohotel.domain.enums.TiposHabitaciones;
import org.example.proyectohotel.repository.dto.HabitacionData;

public class HabitacionMapper {
    public HabitacionData toData(Habitacion habitacion) {
        HabitacionData hd = new HabitacionData();
        hd.id = habitacion.getId();
        hd.estado = habitacion.getEstado().name();
        hd.cantidadPersonas = habitacion.getCantidadPersonas();
        hd.numeroHabitacion = habitacion.getNumeroHabitacion();
        hd.precioNoche = habitacion.getPrecioNoche();
        hd.tipoHabitacion = habitacion.getTiposHabitaciones().name();
        hd.piso = habitacion.getPiso();
        return hd;
    }
    public Habitacion toEntity(HabitacionData hd) {
        Habitacion h = new Habitacion();
        h.setId(hd.id);
        h.setCantidadPersonas(hd.cantidadPersonas);
        h.setEstado(EstadoHabitacion.valueOf(hd.estado));
        h.setNumeroHabitacion(hd.numeroHabitacion);
        h.setPiso(hd.piso);
        h.setPrecioNoche(hd.precioNoche);
        h.setTiposHabitaciones(TiposHabitaciones.valueOf(hd.tipoHabitacion));
        return h;
    }
}
