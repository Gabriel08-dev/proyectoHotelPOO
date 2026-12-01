package org.example.proyectohotel.repository.json;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import org.example.proyectohotel.repository.interfaces.HuespedRepository;
import org.example.proyectohotel.repository.dto.HuespedData;
import org.example.proyectohotel.repository.mapper.HuespedMapper;
import org.example.proyectohotel.utils.LocalDateAdapter;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

public class HuespedJsonRepository implements HuespedRepository {
    private static final Path FILE_PATH = Path.of("data", "huespedes.json");
    private static Gson gson = new GsonBuilder().setPrettyPrinting().registerTypeAdapter(LocalDate.class, new LocalDateAdapter()).create();
    private final HuespedMapper mapper;
    public HuespedJsonRepository(HabitacionRepository habitacionRepository) {
        this.mapper = new HuespedMapper(habitacionRepository);
    }
    private ArrayList<HuespedData> leerDatos() throws IOException {
        if(Files.notExists(FILE_PATH)) {
            return new ArrayList<>();
        }
        String json = Files.readString(FILE_PATH, StandardCharsets.UTF_8);
        if (json.isBlank()) { return new ArrayList<>(); }
        Type tipoLista = new TypeToken<ArrayList<HuespedData>>(){}.getType();
        ArrayList<HuespedData> datos = gson.fromJson(json, tipoLista);
        return datos != null ? datos : new ArrayList<>();
    }
    private void guardarDatos(ArrayList<HuespedData> datos) throws IOException {
        Files.createDirectories(FILE_PATH.getParent());
        String json = gson.toJson(datos);
        Files.writeString(FILE_PATH, json, StandardCharsets.UTF_8);
    }
    public Huesped buscarPorId(int id) {
        try {
            ArrayList<HuespedData> datos = leerDatos();
            for(HuespedData data: datos) {
                if (data.id == id) {
                    return mapper.toEntity(data);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al leer archivo: " + e);
        }
        return null;
    }
    //Lee el json y devuelve toda la lista de objetos
    public ArrayList<Huesped> listar() {
        try{
            ArrayList<HuespedData> datos = leerDatos();
            ArrayList<Huesped> huespedes = new ArrayList<Huesped>();
            for(HuespedData data: datos) {
                huespedes.add(mapper.toEntity(data));
            }
            return huespedes;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void actualizar(Huesped huesped) {
        try {
            boolean encontrada = false;
            ArrayList<HuespedData> data = leerDatos();
            for (int i = 0; i < data.size(); i++) {
                if (data.get(i).id == huesped.getId()) {
                    data.set(i, mapper.toData(huesped));
                    encontrada = true;
                    break;
                }
            }
            if (encontrada) {
                guardarDatos(data);
            } else {
                throw new IllegalArgumentException("No existe un huesped con ese ID.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void eliminarPorId(int id) {
        try {
            ArrayList<HuespedData> datos = leerDatos();
            boolean existe = false;
            for (HuespedData data: datos) {
                if(data.id == id) {
                    existe = true;
                    datos.remove(data);
                    break;
                }
            }
            if (existe) {
                guardarDatos(datos);
            } else {
                throw new IllegalArgumentException("No existe un huesped con ese ID.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void guardar(Huesped huesped) {
        try {
            ArrayList<HuespedData> datos = leerDatos();
            HuespedData data = mapper.toData(huesped);
            for (HuespedData existing : datos) {
                if (existing.id == data.id) {
                    throw new IllegalArgumentException("Ya existe un huesped con el ID: " + data.id);
                }
            }
            datos.add(data);
            guardarDatos(datos);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}