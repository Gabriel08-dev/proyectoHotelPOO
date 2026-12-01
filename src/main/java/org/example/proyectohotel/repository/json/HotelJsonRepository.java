package org.example.proyectohotel.repository.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.proyectohotel.domain.entities.Hotel;
import org.example.proyectohotel.repository.dto.HotelData;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import org.example.proyectohotel.repository.interfaces.HotelRepository;
import org.example.proyectohotel.repository.interfaces.HuespedRepository;
import org.example.proyectohotel.repository.mapper.HotelMapper;
import org.example.proyectohotel.utils.LocalDateAdapter;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

public class HotelJsonRepository implements HotelRepository {
    private static final Path FILE_PATH = Path.of("data", "hoteles.json");
    private static Gson gson = new GsonBuilder().setPrettyPrinting().registerTypeAdapter(LocalDate.class, new LocalDateAdapter()).create();
    private final HotelMapper mapper;
    public HotelJsonRepository(HabitacionRepository habitacionRepository, HuespedRepository huespedRepository) {
        this.mapper = new HotelMapper(habitacionRepository, huespedRepository);
    }
    private ArrayList<HotelData> leerDatos() throws IOException {
        if(Files.notExists(FILE_PATH)) {
            return new ArrayList<>();
        }
        String json = Files.readString(FILE_PATH, StandardCharsets.UTF_8);
        if (json.isBlank()) {
            return new ArrayList<>();
        }
        Type tipoLista = new TypeToken<ArrayList<HotelData>>() {}.getType();
        ArrayList<HotelData> datos = gson.fromJson(json, tipoLista);
        return datos != null ? datos : new ArrayList<>();
    }
    private void guardarDatos(ArrayList<HotelData> datos) throws IOException {
        Files.createDirectories(FILE_PATH.getParent());
        String json = gson.toJson(datos);
        Files.writeString(FILE_PATH, json, StandardCharsets.UTF_8);
    }
    public void guardar(Hotel hotel) {
        try {
            ArrayList<HotelData> datos = leerDatos();
            HotelData data = mapper.toData(hotel);
            for (HotelData existing : datos) {
                if (existing.id == data.id) {
                    throw new IllegalArgumentException("Ya existe un hotel con el ID: " + data.id);
                }
            }
            datos.add(data);
            guardarDatos(datos);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public Hotel buscarPorId(int id) {
        try {
            ArrayList<HotelData> datos = leerDatos();
            for(HotelData data: datos) {
                if (data.id == id) {
                    return mapper.toEntity(data);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al leer archivo: " + e);
        }
        return null;
    }
    public ArrayList<Hotel> listar() {
        try{
            ArrayList<HotelData> datos = leerDatos();
            ArrayList<Hotel> hoteles = new ArrayList<>();
            for(HotelData data: datos) {
                hoteles.add(mapper.toEntity(data));
            }
            return hoteles;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void actualizar(Hotel hotel) {
        try {
            boolean encontrada = false;
            ArrayList<HotelData> data = leerDatos();
            for (int i=0; i<data.size(); i++) {
                if (data.get(i).id == hotel.getId()) {
                    encontrada = true;
                    data.set(i, mapper.toData(hotel));
                    break;
                }
            }
            if (encontrada) {
                guardarDatos(data);
            } else {
                throw new IllegalArgumentException("No existe un hotel con ese ID.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void eliminarPorId(int id) {
        try {
            ArrayList<HotelData> datos = leerDatos();
            boolean existe = false;
            for (HotelData data : datos) {
                if (data.id == id) {
                    existe = true;
                    datos.remove(data);
                    break;
                }
            }
            if (existe) {
                guardarDatos(datos);
            } else {
                throw new IllegalArgumentException("No existe un hotel con ese ID.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
