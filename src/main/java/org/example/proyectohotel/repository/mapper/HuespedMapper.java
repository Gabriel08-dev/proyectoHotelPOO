package org.example.proyectohotel.repository.mapper;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.domain.enums.MetodosDePago;
import org.example.proyectohotel.domain.enums.Servicios;
import org.example.proyectohotel.repository.dto.HuespedData;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import java.util.ArrayList;

public class HuespedMapper {
    private final HabitacionRepository habitacionRepository;
    public HuespedMapper(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }
    public HuespedData toData(Huesped huesped) {
        HuespedData data = new HuespedData();
        data.id = huesped.getId();
        data.nombre = huesped.getNombre();
        data.correo = huesped.getCorreo();
        data.telefono = huesped.getTelefono();
        if (huesped.getHabitacionAsignada() != null) {
            data.habitacionAsignadaId = huesped.getHabitacionAsignada().getId();
        }
        if (huesped.getMetodoDePago() != null) {
            data.metodoDePago = huesped.getMetodoDePago().name();
        }
        data.servicios = new ArrayList<>();
        if (huesped.getServicios() != null) {
            for (Servicios servicio : huesped.getServicios()) {
                if (servicio != null) {
                    data.servicios.add(servicio.name());
                }
            }
        }
        return data;
    }
    public Huesped toEntity(HuespedData data) {
        Huesped huesped = new Huesped();
        huesped.setId(data.id);
        huesped.setNombre(data.nombre);
        huesped.setCorreo(data.correo);
        huesped.setTelefono(data.telefono);
        if (data.habitacionAsignadaId != null) {
            huesped.setHabitacionAsignada(habitacionRepository.buscarPorId(data.habitacionAsignadaId));
        }
        if (data.metodoDePago != null) {
            huesped.setMetodoDePago(
                    MetodosDePago.valueOf(data.metodoDePago)
            );
        }
        if (data.servicios != null) {
            for (String servicio : data.servicios) {
                huesped.requerirServicio(
                        Servicios.valueOf(servicio)
                );
            }
        }
        return huesped;
    }
}