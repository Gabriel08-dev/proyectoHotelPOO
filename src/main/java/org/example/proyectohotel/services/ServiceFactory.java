package org.example.proyectohotel.services;

import org.example.proyectohotel.repository.RepositoryFactory;
import org.example.proyectohotel.utils.IdGenerator.*;

public class ServiceFactory {
    private final EmpleadoService empleadoService;
    private final EstadiaService estadiaService;
    private final FacturaService facturaService;
    private final HabitacionService habitacionService;
    private final HotelService hotelService;
    private final HuespedService huespedService;
    private final ReservacionService reservacionService;
    private final RepositoryFactory repositorios = new RepositoryFactory();
    private final IdGenerator empleadoIdGenerator;
    private final IdGenerator estadiaIdGenerator;
    private final IdGenerator facturaIdGenerator;
    private final IdGenerator habitacionIdGenerator;
    private final IdGenerator huespedIdGenerator;
    private final IdGenerator reservacionIdGenerator;

    public ServiceFactory() {
        this.empleadoIdGenerator = new EmpleadoIdGenerator(repositorios.getEmpleadoRepository());
        this.estadiaIdGenerator = new EstadiaIdGenerator(repositorios.getEstadiaRepository());
        this.facturaIdGenerator = new FacturaIdGenerator(repositorios.getFacturaRepository());
        this.habitacionIdGenerator = new HabitacionIdGenerator(repositorios.getHabitacionRepository());
        this.huespedIdGenerator = new HuespedIdGenerator(repositorios.getHuespedRepository());
        this.reservacionIdGenerator = new ReservacionIdGenerator(repositorios.getReservacionRepository());
        this.empleadoService = new EmpleadoService(repositorios.getEmpleadoRepository(), repositorios.getHotelRepository(), repositorios.getHabitacionRepository(), getEmpleadoIdGenerator());
        this.estadiaService = new EstadiaService(repositorios.getEstadiaRepository(), repositorios.getReservacionRepository(), repositorios.getHabitacionRepository(), getEstadiaIdGenerator());
        this.facturaService = new FacturaService(repositorios.getEstadiaRepository(), repositorios.getFacturaRepository(), getFacturaIdGenerator());
        this.habitacionService = new HabitacionService(repositorios.getHabitacionRepository(), repositorios.getHotelRepository(), getHabitacionIdGenerator());
        this.hotelService = new HotelService(repositorios.getHotelRepository(), repositorios.getHuespedRepository(), repositorios.getHabitacionRepository(), repositorios.getEmpleadoRepository());
        this.huespedService = new HuespedService(repositorios.getHuespedRepository(), getHuespedIdGenerator());
        this.reservacionService = new ReservacionService(repositorios.getReservacionRepository(), repositorios.getHotelRepository(), repositorios.getHuespedRepository(), repositorios.getHabitacionRepository(), getReservacionIdGenerator());
    }
    public IdGenerator getEmpleadoIdGenerator() {return empleadoIdGenerator;}
    public IdGenerator getEstadiaIdGenerator() {return estadiaIdGenerator;}
    public IdGenerator getFacturaIdGenerator() {return facturaIdGenerator;}
    public IdGenerator getHabitacionIdGenerator() {return habitacionIdGenerator;}
    public IdGenerator getHuespedIdGenerator() {return huespedIdGenerator;}
    public IdGenerator getReservacionIdGenerator() {return reservacionIdGenerator;}
    public EmpleadoService getEmpleadoService() {return empleadoService;}
    public EstadiaService getEstadiaService() {return estadiaService;}
    public FacturaService getFacturaService() {return facturaService;}
    public HabitacionService getHabitacionService() {return habitacionService;}
    public HotelService getHotelService() {return hotelService;}
    public HuespedService getHuespedService() {return huespedService;}
    public ReservacionService getReservacionService() {return reservacionService;}
}
