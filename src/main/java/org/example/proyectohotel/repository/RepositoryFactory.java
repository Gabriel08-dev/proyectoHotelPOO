package org.example.proyectohotel.repository;

import org.example.proyectohotel.repository.interfaces.*;
import org.example.proyectohotel.repository.json.*;

public class RepositoryFactory {
    //Clase que instancia todas las persistencias de todos los objetos para no importar las diferentes clases si
    //no que llamar a una sola y esta comparta todas las persistencias y repositorios.
    private final HabitacionRepository habitacionRepository;
    private final HuespedRepository huespedRepository;
    private final HotelRepository hotelRepository;
    private final EmpleadoRepository empleadoRepository;
    private final ReservacionRepository reservacionRepository;
    private final EstadiaRepository estadiaRepository;
    private final FacturaRepository facturaRepository;
    public RepositoryFactory() {
        this.habitacionRepository = new HabitacionJsonRepository();
        this.huespedRepository = new HuespedJsonRepository(this.habitacionRepository);
        this.hotelRepository = new HotelJsonRepository(this.habitacionRepository, this.huespedRepository);
        this.empleadoRepository = new EmpleadoJsonRepository(this.hotelRepository);
        this.reservacionRepository = new ReservacionJsonRepository(this.hotelRepository, this.huespedRepository, this.habitacionRepository);
        this.estadiaRepository = new EstadiaJsonRepository(this.hotelRepository, this.huespedRepository, this.habitacionRepository, this.reservacionRepository);
        this.facturaRepository = new FacturaJsonRepository();
    }

    public HabitacionRepository getHabitacionRepository() {return habitacionRepository;}
    public HuespedRepository getHuespedRepository() {return huespedRepository;}
    public HotelRepository getHotelRepository() {return hotelRepository;}
    public EmpleadoRepository getEmpleadoRepository() {return empleadoRepository;}
    public ReservacionRepository getReservacionRepository() {return reservacionRepository;}
    public EstadiaRepository getEstadiaRepository() {return estadiaRepository;}
    public FacturaRepository getFacturaRepository() {return facturaRepository;}
}
