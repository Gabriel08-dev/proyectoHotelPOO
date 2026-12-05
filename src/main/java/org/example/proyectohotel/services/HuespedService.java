package org.example.proyectohotel.services;

import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.domain.enums.MetodosDePago;
import org.example.proyectohotel.domain.enums.Servicios;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import org.example.proyectohotel.repository.interfaces.HuespedRepository;
import org.example.proyectohotel.utils.IdGenerator.IdGenerator;

import java.util.ArrayList;

public class HuespedService {
    private final HuespedRepository huespedRepository;
    private final IdGenerator idGenerator;
    public HuespedService(HuespedRepository huespedRepository, IdGenerator idGenerator) {
        this.huespedRepository = huespedRepository;
        this.idGenerator = idGenerator;
    }
    public Huesped buscarPorId(int id) {
        return huespedRepository.buscarPorId(id) != null ? huespedRepository.buscarPorId(id) : null;
    }
    public ArrayList<Huesped> listar() {
        return huespedRepository.listar();
    }
    public void crearHuesped( String nombre, String correo, String telefono, ArrayList<Servicios> servicios, MetodosDePago mtp) {
        Huesped huesped = new Huesped();
        huesped.setId(idGenerator.generarId());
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
        if (servicios == null) {
            servicios = new ArrayList<>();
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
    }
    public void eliminarHuesped(int id) {
        Huesped huesped = huespedRepository.buscarPorId(id);
        if (huesped == null) {
            throw new IllegalArgumentException("Huesped no existente");
        }
        huespedRepository.eliminarPorId(id);
    }
    public void actualizarHuesped(int id, String nombre, String correo, String telefono, ArrayList<Servicios> servicios, MetodosDePago mtp) {
        Huesped huesped = huespedRepository.buscarPorId(id);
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
        if (servicios == null) {
            servicios = new ArrayList<>();
        }
        huesped.getServicios().clear();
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
        huespedRepository.actualizar(huesped);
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
                huesped.eliminarServicio(servicio);
            } else {
                throw new IllegalArgumentException("Servicio nulo");
            }
            huespedRepository.actualizar(huesped);
        } else {
            throw new IllegalArgumentException("Huesped nulo");
        }
    }
}
