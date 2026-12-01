package org.example.proyectohotel.repository.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.proyectohotel.domain.entities.Reservacion;
import org.example.proyectohotel.repository.dto.ReservacionData;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import org.example.proyectohotel.repository.interfaces.HotelRepository;
import org.example.proyectohotel.repository.interfaces.HuespedRepository;
import org.example.proyectohotel.repository.interfaces.ReservacionRepository;
import org.example.proyectohotel.repository.mapper.ReservacionMapper;
import org.example.proyectohotel.utils.LocalDateAdapter;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

public class ReservacionJsonRepository implements ReservacionRepository {
    private static final Path FILE_PATH = Path.of("data", "reservaciones.json");
    private final ReservacionMapper mapper;
    private static Gson gson = new GsonBuilder().setPrettyPrinting().registerTypeAdapter(LocalDate.class, new LocalDateAdapter()).create();

    public ReservacionJsonRepository(HotelRepository hotelRepository,
                                     HuespedRepository huespedRepository,
                                     HabitacionRepository habitacionRepository) {
        this.mapper = new ReservacionMapper(hotelRepository, huespedRepository, habitacionRepository);
    }
    private ArrayList<ReservacionData> leerDatos() throws IOException {
        if(Files.notExists(FILE_PATH)) {
            return new ArrayList<>();
        }
        String json = Files.readString(FILE_PATH, StandardCharsets.UTF_8);
        if (json.isBlank()) {
            return new ArrayList<>();
        }
        Type tipoLista = new TypeToken<ArrayList<ReservacionData>>() {}.getType();
        ArrayList<ReservacionData> datos = gson.fromJson(json, tipoLista);
        return datos != null ? datos : new ArrayList<>();
    }
    private void guardarDatos(ArrayList<ReservacionData> datos) throws IOException {
        Files.createDirectories(FILE_PATH.getParent());
        String json = gson.toJson(datos);
        Files.writeString(FILE_PATH, json, StandardCharsets.UTF_8);
    }
    public void guardar(Reservacion reserva) {
        try {
            ArrayList<ReservacionData> datos = leerDatos();
            ReservacionData data = mapper.toData(reserva);
            for (ReservacionData existing : datos) {
                if (existing.id == data.id) {
                    throw new IllegalArgumentException("Ya existe una reservacion con el ID: " + data.id);
                }
            }
            datos.add(data);
            guardarDatos(datos);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public Reservacion buscarPorId(int id){
        try {
            ArrayList<ReservacionData> datos = leerDatos();
            for(ReservacionData data: datos) {
                if (data.id == id) {
                    return mapper.toEntity(data);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al leer archivo: " + e);
        }
        return null;
    }
    public ArrayList<Reservacion> listar(){
        try{
            ArrayList<ReservacionData> datos = leerDatos();
            ArrayList<Reservacion> reservaciones = new ArrayList<>();
            for(ReservacionData data: datos) {
                reservaciones.add(mapper.toEntity(data));
            }
            return reservaciones;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void actualizar(Reservacion reserva){
        try {
            boolean encontrada = false;
            ArrayList<ReservacionData> data = leerDatos();
            for (int i = 0; i < data.size(); i++) {
                if (data.get(i).id == reserva.getId()) {
                    data.set(i, mapper.toData(reserva));
                    encontrada = true;
                    break;
                }
            }
            if (encontrada) {
                guardarDatos(data);
            } else {
                throw new IllegalArgumentException("No existe una reservacion con ese ID.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void eliminarPorId(int id){
        try {
            ArrayList<ReservacionData> datos = leerDatos();
            boolean existe = false;
            for (ReservacionData data: datos) {
                if(data.id == id) {
                    existe = true;
                    datos.remove(data);
                    break;
                }
            }
            if (existe) {
                guardarDatos(datos);
            } else {
                throw new IllegalArgumentException("No existe una reservacion con ese ID.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}