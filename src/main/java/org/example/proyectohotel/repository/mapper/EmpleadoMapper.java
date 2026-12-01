package org.example.proyectohotel.repository.mapper;

import org.example.proyectohotel.domain.entities.Empleado;
import org.example.proyectohotel.domain.entities.EmpleadoAdministracion;
import org.example.proyectohotel.domain.entities.EmpleadoAseo;
import org.example.proyectohotel.domain.entities.EmpleadoMantenimiento;
import org.example.proyectohotel.repository.dto.EmpleadoData;
import org.example.proyectohotel.repository.interfaces.HotelRepository;

public class EmpleadoMapper {
    private final HotelRepository hotelRepository;
    public EmpleadoMapper(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }
    public EmpleadoData toData(Empleado empleado) {
        EmpleadoData ed = new EmpleadoData();
        ed.nombre = empleado.getNombre();
        ed.bono = empleado.getBono();
        ed.horasLaborales = empleado.getHorasLaborales();
        ed.id = empleado.getId();
        ed.hotelId = empleado.getHotel() != null ? empleado.getHotel().getId() : null;
        ed.salarioH = empleado.getSalario();
        ed.telefono = empleado.getTelefono();
        ed.correo = empleado.getCorreo();
        switch (empleado) {
            case EmpleadoAdministracion empleadoAdministracion -> {
                ed.tipoEmpleado = "ADMINISTRACION";
            }
            case EmpleadoMantenimiento empleadoMantenimiento -> {
                ed.tipoEmpleado = "MANTENIMIENTO";
                ed.habitacionesArregladas = empleadoMantenimiento.getHabitacionesArregladas();
            }
            case EmpleadoAseo empleadoAseo -> {
                ed.tipoEmpleado = "ASEO";
                ed.habitacionesLimpiadas = empleadoAseo.getHabitacionesLimpiadas();
            }
            default -> throw new IllegalArgumentException("Instancia de objeto invalida");
        }
        return ed;
    }
    public Empleado toEntity(EmpleadoData ed) {
        Empleado empleado;
        switch (ed.tipoEmpleado) {
            case "ADMINISTRACION" -> {
                empleado = new EmpleadoAdministracion();
            }
            case "MANTENIMIENTO" -> {
                EmpleadoMantenimiento em = new EmpleadoMantenimiento();
                em.setHabitacionesArregladas(ed.habitacionesArregladas);
                empleado = em;
            }
            case "ASEO" -> {
                EmpleadoAseo ea = new EmpleadoAseo();
                ea.setHabitacionesLimpiadas(ed.habitacionesLimpiadas);
                empleado = ea;
            }
            default -> throw new IllegalArgumentException("Tipo de empleado invalido");
        }
        empleado.setCorreo(ed.correo);
        empleado.setId(ed.id);
        empleado.setNombre(ed.nombre);
        empleado.setBono(ed.bono);
        empleado.setHorasLaborales(ed.horasLaborales);
        empleado.setSalario(ed.salarioH);
        empleado.setTelefono(ed.telefono);
        if (ed.hotelId != null) {
            empleado.setHotel(hotelRepository.buscarPorId(ed.hotelId));
        }
        return empleado;
    }
}
