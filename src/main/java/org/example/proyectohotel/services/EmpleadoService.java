package org.example.proyectohotel.services;

import org.example.proyectohotel.domain.entities.*;
import org.example.proyectohotel.domain.enums.EstadoHabitacion;
import org.example.proyectohotel.domain.enums.TipoEmpleado;
import org.example.proyectohotel.repository.interfaces.EmpleadoRepository;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import org.example.proyectohotel.repository.interfaces.HotelRepository;

import java.util.ArrayList;

public class EmpleadoService {
    private final EmpleadoRepository empleadoRepository;
    private final HotelRepository hotelRepository;
    private final HabitacionRepository habitacionRepository;
    public EmpleadoService(EmpleadoRepository empleadoRepository, HotelRepository hotelRepository, HabitacionRepository habitacionRepository) {
        this.empleadoRepository = empleadoRepository;
        this.hotelRepository = hotelRepository;
        this.habitacionRepository = habitacionRepository;
    }
    public Empleado buscarPorId(int id) {
        return empleadoRepository.buscarPorId(id) != null ? empleadoRepository.buscarPorId(id) : null;
    }
    public ArrayList<Empleado> listar() {
        return empleadoRepository.listar();
    }
    public void crearEmpleado(int id, String nombre, String correo, int idHotel,
                              String telefono, int horasLaborales, double salarioH,
                              TipoEmpleado tipoEmpleado) {
        Empleado empleado = getEmpleado(tipoEmpleado);
        empleado.setBono(empleado.calcularBono());
        if (id >= 0) {
            empleado.setId(id);
        } else {
            throw new IllegalArgumentException("Id nulo");
        }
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
        Hotel hotel = hotelRepository.buscarPorId(idHotel);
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
    public void actualizarEmpleado(int id, String nombre, String correo, int idHotel,
                              String telefono, int horasLaborales, double salarioH) {
        Empleado empleado = empleadoRepository.buscarPorId(id);
        if (empleado == null) {
            throw new IllegalArgumentException("Empleado no encontrado");
        }
        Hotel hotel = hotelRepository.buscarPorId(idHotel);
        if (hotel == null) {
            throw new IllegalArgumentException("Hotel invalido");
        }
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
        int index = hotel.getEmpleados().indexOf(empleado);
        hotel.getEmpleados().set(index, empleado);
        hotelRepository.actualizar(hotel);
    }
    public void eliminarEmpleado(int id) {
        Empleado empleado = empleadoRepository.buscarPorId(id);
        Hotel hotel = hotelRepository.buscarPorId(empleado.getHotel().getId());
        int index = hotel.getEmpleados().indexOf(empleado);
        if (empleado != null) {
            empleadoRepository.eliminarPorId(id);
            hotel.getEmpleados().remove(index);
            hotelRepository.actualizar(hotel);
        } else {
            throw new IllegalArgumentException("Empleado no encontrado");
        }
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
        Habitacion habitacion = habitacionRepository.buscarPorId(idHabitacion);
        int habitacionesLimpiadas = empleadoAseo.getHabitacionesLimpiadas();
        if (habitacion.getEstado() == EstadoHabitacion.SUCIA) {
            habitacion.marcarComoDisponible();
            habitacionesLimpiadas += 1;
            empleadoAseo.setHabitacionesLimpiadas(habitacionesLimpiadas);
            empleadoRepository.actualizar(empleadoAseo);
            habitacionRepository.actualizar(habitacion);
        }
    }
    public void arreglarHabitacion(int idHabitacion, EmpleadoMantenimiento empleadoMantenimiento) {
        Habitacion habitacion = habitacionRepository.buscarPorId(idHabitacion);
        int habitacionesArregladas = empleadoMantenimiento.getHabitacionesArregladas();
        if (habitacion.getEstado() == EstadoHabitacion.FUERA_DE_SERVICIO) {
            habitacion.marcarComoDisponible();
            habitacionesArregladas += 1;
            empleadoMantenimiento.setHabitacionesArregladas(habitacionesArregladas);
            empleadoRepository.actualizar(empleadoMantenimiento);
            habitacionRepository.actualizar(habitacion);
        }
    }
}
