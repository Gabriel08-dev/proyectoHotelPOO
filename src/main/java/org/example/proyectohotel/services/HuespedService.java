package org.example.proyectohotel.services;

import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.domain.enums.MetodosDePago;
import org.example.proyectohotel.domain.enums.Servicios;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import org.example.proyectohotel.repository.interfaces.HuespedRepository;

import java.util.ArrayList;

public class HuespedService {
    private final HuespedRepository huespedRepository;
    private final HabitacionRepository habitacionRepository;
    public HuespedService(HuespedRepository huespedRepository, HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
        this.huespedRepository = huespedRepository;
    }
    public Huesped buscarPorId(int id) {
        return huespedRepository.buscarPorId(id) != null ? huespedRepository.buscarPorId(id) : null;
    }
    public ArrayList<Huesped> listar() {
        return huespedRepository.listar();
    }
    public void crearHuesped(int id, String nombre, String correo, String telefono, int idHabitacion, ArrayList<Servicios> servicios, MetodosDePago mtp) {
        Huesped huesped = new Huesped();
        Habitacion habitacion = habitacionRepository.buscarPorId(idHabitacion);
        if (id>=0) {
            huesped.setId(id);
        } else {
            throw new IllegalArgumentException("El id no puede ser negativo");
        }
        if (nombre != null ) {
            if (!nombre.isEmpty()) {
                huesped.setNombre(nombre);
            } else {
                throw new IllegalArgumentException("El nombre no puede estar vacio");
            }
        } else {
            throw new IllegalArgumentException("Nombre nulo");
        }
        if (correo != null ) {
            if (!correo.isEmpty()) {
                huesped.setCorreo(correo);
            } else {
                throw new IllegalArgumentException("El correo no puede estar vacio");
            }
        } else {
            throw new IllegalArgumentException("Correo nulo");
        }
        if (telefono != null ) {
            if (!telefono.isEmpty()) {
                huesped.setTelefono(telefono);
            } else {
                throw new IllegalArgumentException("El telefono no puede estar vacio");
            }
        } else {
            throw new IllegalArgumentException("Telefono nulo");
        }
        if (habitacion != null) {
            huesped.setHabitacionAsignada(habitacion);
        } else {
            throw new IllegalArgumentException("Habitacion inexistente");
        }
        for (Servicios servicio: servicios) {
            if (servicio != null) {
                huesped.requerirServicio(servicio);
            } else {
                throw new IllegalArgumentException("Servicio nulo");
            }
        }
        if (mtp != null) {
            huesped.setMetodoDePago(mtp);
        } else {
            throw new IllegalArgumentException("Metodo de Pago nulo");
        }
        huespedRepository.guardar(huesped);
        habitacion.marcarComoReservada();
        habitacionRepository.actualizar(habitacion);
    }
    public void eliminarHuesped(int id) {
        Huesped huesped = huespedRepository.buscarPorId(id);
        if (huesped == null) {
            throw new IllegalArgumentException("Huesped nulo");
        }
        huesped.getHabitacionAsignada().marcarComoDisponible();
        huespedRepository.eliminarPorId(id);
        habitacionRepository.actualizar(huesped.getHabitacionAsignada());
    }
    public void agregarServicio(int idHuesped, Servicios servicio) {
        Huesped huesped = huespedRepository.buscarPorId(idHuesped);
        if (huesped != null) {
            if(servicio != null) {
                huesped.requerirServicio(servicio);
            } else {
                throw new IllegalArgumentException("Servicio nulo");
            }
            huespedRepository.actualizar(huesped);
        } else {
            throw new IllegalArgumentException("Huesped nulo");
        }
    }
    public void eliminarServicio(int idHuesped, Servicios servicio) {
        Huesped huesped = huespedRepository.buscarPorId(idHuesped);
        if (huesped != null) {
            if(servicio != null) {
                huesped.getServicios().remove(servicio);
            } else {
                throw new IllegalArgumentException("Servicio nulo");
            }
            huespedRepository.actualizar(huesped);
        } else {
            throw new IllegalArgumentException("Huesped nulo");
        }
    }
}
