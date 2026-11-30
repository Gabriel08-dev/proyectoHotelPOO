package org.example.proyectohotel.repository.mapper;
import org.example.proyectohotel.domain.entities.Hotel;
import org.example.proyectohotel.repository.dto.HotelData;

public class HotelMapper {
    public HotelData toData(Hotel hotel) {
        HotelData hd = new HotelData();
        hd.id = hotel.getId();
        hd.nombre = hotel.getNombre();
        hd.correo = hotel.getCorreo();
        hd.direccion = hotel.getDireccion();
        hd.telefono = hotel.getTelefono();
        hd.empleados = hotel.getEmpleados();
        hd.habitaciones = hotel.getHabitaciones();
        hd.huespedes = hotel.getHuespedes();
        return hd;
    }
    public Hotel toEntity(HotelData hd) {
        Hotel hotel = new Hotel();
        hotel.setId(hd.id);
        hotel.setCorreo(hd.correo);
        hotel.setDireccion(hd.direccion);
        hotel.setNombre(hd.nombre);
        hotel.setTelefono(hd.telefono);
        hotel.setEmpleados(hd.empleados);
        hotel.setHabitaciones(hd.habitaciones);
        hotel.setHuespedes(hd.huespedes);
        return hotel;
    }
}
