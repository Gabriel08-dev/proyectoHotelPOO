package org.example.proyectohotel.services;

import org.example.proyectohotel.domain.entities.*;
import org.example.proyectohotel.domain.enums.EstadoHabitacion;
import org.example.proyectohotel.domain.enums.TipoEmpleado;
import org.example.proyectohotel.repository.interfaces.EmpleadoRepository;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import org.example.proyectohotel.repository.interfaces.HotelRepository;
import org.example.proyectohotel.utils.IdGenerator.IdGenerator;

import java.util.ArrayList;

public class EmpleadoService {
    private final EmpleadoRepository empleadoRepository;
    private final HotelRepository hotelRepository;
    private final HabitacionRepository habitacionRepository;
    private final IdGenerator generator;
    public EmpleadoService(EmpleadoRepository empleadoRepository, HotelRepository hotelRepository, HabitacionRepository habitacionRepository, IdGenerator generator) {
        this.empleadoRepository = empleadoRepository;
        this.hotelRepository = hotelRepository;
        this.habitacionRepository = habitacionRepository;
        this.generator = generator;
    }
    public Empleado buscarPorId(int id) {
        return empleadoRepository.buscarPorId(id);
    }
    public ArrayList<Empleado> listar() {
        return empleadoRepository.listar();
    }
    public void crearEmpleado( String nombre, String correo,
                              String telefono, int horasLaborales, double salarioH,
                              TipoEmpleado tipoEmpleado) {
        Empleado empleado = getEmpleado(tipoEmpleado);
        empleado.setBono(empleado.calcularBono());
        empleado.setId(generator.generarId());
        if (horasLaborales >= 0) {
            empleado.setHorasLaborales(horasLaborales);
        } else {
            throw new IllegalArgumentException("Horas Laborales nulo");
        }
        if (salarioH >= 0) {
            empleado.setSalario(salarioH);
        } else {
            throw new IllegalArgumentException("Horas Laborales nulo");
        }
        Hotel hotel = hotelRepository.buscarPorId(0);
        if (hotel != null) {
            empleado.setHotel(hotel);
        } else {
            throw new IllegalArgumentException("Hotel invalido");
        }
        if (nombre != null) {
            if (!nombre.isEmpty()) {
                empleado.setNombre(nombre);
            } else {
                throw new IllegalArgumentException("Nombre vacio");
            } 
        } else {
            throw new IllegalArgumentException("Nombre nulo");
        }
        if (correo != null) {
            if (!correo.isEmpty()) {
                empleado.setCorreo(correo);
            } else {
                throw new IllegalArgumentException("Correo vacio");
            }
        } else {
            throw new IllegalArgumentException("Correo nulo");
        }
        if (telefono != null) {
            if (!telefono.isEmpty()) {
                empleado.setTelefono(telefono);
            } else {
                throw new IllegalArgumentException("Telefono vacio");
            }
        } else {
            throw new IllegalArgumentException("Telefono nulo");
        }
        empleadoRepository.guardar(empleado);
        hotel.getEmpleados().add(empleado);
        hotelRepository.actualizar(hotel);
    }
    public void actualizarEmpleado(int id, String nombre, String correo,
                              String telefono, int horasLaborales, double salarioH) {
        Empleado empleado = empleadoRepository.buscarPorId(id);
        if (empleado == null) {
            throw new IllegalArgumentException("Empleado no encontrado");
        }
        Hotel hotel = hotelRepository.buscarPorId(0);
        if (hotel == null) {
            throw new IllegalArgumentException("Hotel invalido");
        }
        empleado.setHotel(hotel);
        empleado.setBono(empleado.calcularBono());
        if (horasLaborales >= 0) {
            empleado.setHorasLaborales(horasLaborales);
        } else {
            throw new IllegalArgumentException("Horas Laborales nulo");
        }
        if (salarioH >= 0) {
            empleado.setSalario(salarioH);
        } else {
            throw new IllegalArgumentException("Horas Laborales nulo");
        }
        if (nombre != null) {
            if (!nombre.isEmpty()) {
                empleado.setNombre(nombre);
            } else {
                throw new IllegalArgumentException("Nombre vacio");
            }
        } else {
            throw new IllegalArgumentException("Nombre nulo");
        }
        if (correo != null) {
            if (!correo.isEmpty()) {
                empleado.setCorreo(correo);
            } else {
                throw new IllegalArgumentException("Correo vacio");
            }
        } else {
            throw new IllegalArgumentException("Correo nulo");
        }
        if (telefono != null) {
            if (!telefono.isEmpty()) {
                empleado.setTelefono(telefono);
            } else {
                throw new IllegalArgumentException("Telefono vacio");
            }
        } else {
            throw new IllegalArgumentException("Telefono nulo");
        }
        empleadoRepository.actualizar(empleado);
    }
    public void eliminarEmpleado(int id) {
        Empleado empleado = empleadoRepository.buscarPorId(id);
        if (empleado == null) {
            throw new IllegalArgumentException("Empleado no encontrado");
        }
        empleadoRepository.eliminarPorId(id);
    }
    private static Empleado getEmpleado(TipoEmpleado tipoEmpleado) {
        Empleado empleado;
        if (tipoEmpleado != null) {
            switch (tipoEmpleado) {
                case MANTENIMIENTO -> empleado = new EmpleadoMantenimiento();
                case ASEO -> empleado = new EmpleadoAseo();
                case ADMINISTRACION -> empleado = new EmpleadoAdministracion();
                default -> throw new IllegalArgumentException("Tipo invalido");
            }
        } else {
            throw new IllegalArgumentException("Tipo de empleado nulo");
        }
        return empleado;
    }
    public double calcularSalario(int id) {
        Empleado empleado = empleadoRepository.buscarPorId(id);
        if (empleado == null) {
            throw new IllegalArgumentException("Empleado no encontrado");
        }
        return empleado.calcularSalario();
    }
    public void asearHabitacion(int idHabitacion, EmpleadoAseo empleadoAseo) {
        if (empleadoAseo == null) {
            throw new IllegalArgumentException("Empleado de aseo inexistente");
        }
        Empleado empleado = empleadoRepository.buscarPorId(empleadoAseo.getId());
        if (!(empleado instanceof EmpleadoAseo)) {
            throw new IllegalArgumentException("El empleado no pertenece al area de aseo");
        }
        Habitacion habitacion = habitacionRepository.buscarPorId(idHabitacion);
        if (habitacion == null) {
            throw new IllegalArgumentException("Habitacion inexistente");
        }
        if (habitacion.getEstado() != EstadoHabitacion.SUCIA) {
            throw new IllegalStateException("La habitacion no esta sucia");
        }
        EmpleadoAseo aseo = (EmpleadoAseo) empleado;
        aseo.asearHabitacion(habitacion);
        aseo.setBono(aseo.calcularBono());
        empleadoRepository.actualizar(aseo);
        habitacionRepository.actualizar(habitacion);
    }
    public void arreglarHabitacion(int idHabitacion, EmpleadoMantenimiento empleadoMantenimiento) {
        if (empleadoMantenimiento == null) {
            throw new IllegalArgumentException("Empleado de mantenimiento inexistente");
        }
        Empleado empleado = empleadoRepository.buscarPorId(
                empleadoMantenimiento.getId()
        );
        if (!(empleado instanceof EmpleadoMantenimiento)) {
            throw new IllegalArgumentException(
                    "El empleado no pertenece al area de mantenimiento"
            );
        }
        Habitacion habitacion = habitacionRepository.buscarPorId(idHabitacion);
        if (habitacion == null) {
            throw new IllegalArgumentException("Habitacion inexistente");
        }
        if (habitacion.getEstado() != EstadoHabitacion.FUERA_DE_SERVICIO) {
            throw new IllegalStateException(
                    "La habitacion no esta fuera de servicio"
            );
        }
        EmpleadoMantenimiento mantenimiento = (EmpleadoMantenimiento) empleado;
        mantenimiento.arreglarHabitacion(habitacion);
        mantenimiento.setBono(mantenimiento.calcularBono());
        empleadoRepository.actualizar(mantenimiento);
        habitacionRepository.actualizar(habitacion);
    }
}
