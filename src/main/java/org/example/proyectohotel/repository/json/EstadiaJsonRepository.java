package org.example.proyectohotel.repository.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.proyectohotel.domain.entities.Estadia;
import org.example.proyectohotel.repository.dto.EstadiaData;
import org.example.proyectohotel.repository.interfaces.*;
import org.example.proyectohotel.repository.mapper.EstadiaMapper;
import org.example.proyectohotel.utils.LocalDateAdapter;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

public class EstadiaJsonRepository implements EstadiaRepository {
    private static final Path FILE_PATH = Path.of("data", "estadias.json");
    private static Gson gson = new GsonBuilder().setPrettyPrinting().registerTypeAdapter(LocalDate.class, new LocalDateAdapter()).create();
    private final EstadiaMapper mapper;
    public EstadiaJsonRepository(HotelRepository hotelRepository,
                                 HuespedRepository huespedRepository,
                                 HabitacionRepository habitacionRepository,
                                 ReservacionRepository reservacionRepository) {
        mapper = new EstadiaMapper(habitacionRepository, hotelRepository, huespedRepository, reservacionRepository);
    }
    private ArrayList<EstadiaData> leerDatos() throws IOException {
        if(Files.notExists(FILE_PATH)) {
            return new ArrayList<>();
        }
        String json = Files.readString(FILE_PATH, StandardCharsets.UTF_8);
        if (json.isBlank()) {
            return new ArrayList<>();
        }
        Type tipoLista = new TypeToken<ArrayList<EstadiaData>>() {}.getType();
        ArrayList<EstadiaData> datos = gson.fromJson(json, tipoLista);
        return datos != null ? datos : new ArrayList<>();
    }
    private void guardarDatos(ArrayList<EstadiaData> datos) throws IOException {
        Files.createDirectories(FILE_PATH.getParent());
        String json = gson.toJson(datos);
        Files.writeString(FILE_PATH, json, StandardCharsets.UTF_8);
    }
    public void guardar(Estadia estadia){
        try {
            ArrayList<EstadiaData> datos = leerDatos();
            EstadiaData data = mapper.toData(estadia);
            for (EstadiaData existing : datos) {
                if (existing.id == data.id) {
                    throw new IllegalArgumentException("Ya existe una estadia con el ID: " + data.id);
                }
            }
            datos.add(data);
            guardarDatos(datos);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public Estadia buscarPorId(int id){
        try {
            ArrayList<EstadiaData> datos = leerDatos();
            for(EstadiaData data: datos) {
                if (data.id == id) {
                    return mapper.toEntity(data);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al leer archivo: " + e);
        }
        return null;
    }
    public ArrayList<Estadia> listar(){
        try{
            ArrayList<EstadiaData> datos = leerDatos();
            ArrayList<Estadia> estadias = new ArrayList<>();
            for(EstadiaData data: datos) {
                estadias.add(mapper.toEntity(data));
            }
            return estadias;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void actualizar(Estadia estadia){
        try {
            boolean encontrada = false;
            ArrayList<EstadiaData> data = leerDatos();
            for (int i = 0; i < data.size(); i++) {
                if (data.get(i).id == estadia.getId()) {
                    data.set(i, mapper.toData(estadia));
                    encontrada = true;
                    break;
                }
            }
            if (encontrada) {
                guardarDatos(data);
            } else {
                throw new IllegalArgumentException("No existe una estadia con ese ID.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void eliminarPorId(int id){
        try {
            ArrayList<EstadiaData> datos = leerDatos();
            boolean existe = false;
            for (EstadiaData data: datos) {
                if(data.id == id) {
                    existe = true;
                    datos.remove(data);
                    break;
                }
            }
            if (existe) {
                guardarDatos(datos);
            } else {
                throw new IllegalArgumentException("No existe una estadia con ese ID.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
