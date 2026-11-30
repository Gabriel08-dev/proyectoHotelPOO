package org.example.proyectohotel.repository.json;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.repository.HabitacionRepository;
import org.example.proyectohotel.repository.dto.HabitacionData;
import org.example.proyectohotel.repository.mapper.HabitacionMapper;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class HabitacionJsonRepository implements HabitacionRepository {
    private static final Path FILE_PATH = Path.of("data", "habitaciones.json");
    private Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final HabitacionMapper mapper = new HabitacionMapper();
    private ArrayList<HabitacionData> leerDatos() throws IOException {
        if(Files.notExists(FILE_PATH)) {
            return new ArrayList<>();
        }
        String json = Files.readString(FILE_PATH, StandardCharsets.UTF_8);
        if (json.isBlank()) {
            return new ArrayList<>();
        }
        Type tipoLista = new TypeToken<ArrayList<HabitacionData>>() {}.getType();
        ArrayList<HabitacionData> datos = gson.fromJson(json, tipoLista);
        return datos != null ? datos : new ArrayList<>();
    }
    private void guardarDatos(ArrayList<HabitacionData> datos) throws IOException {
        Files.createDirectories(FILE_PATH.getParent());
        String json = gson.toJson(datos);
        Files.writeString(FILE_PATH, json, StandardCharsets.UTF_8);
    }
    public void guardar(Habitacion habitacion) {

    }
    public Habitacion buscarPorId(int id) {
        try {
            ArrayList<HabitacionData> datos = leerDatos();
            for(HabitacionData data: datos) {
                if (data.id == id) {
                    return mapper.toEntity(data);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al leer archivo: " + e);
        }
        return null;
    }
    public ArrayList<Habitacion> listar() {
        try{
            ArrayList<HabitacionData> datos = leerDatos();
            ArrayList<Habitacion> habitaciones = new ArrayList<Habitacion>();
            for(HabitacionData data: datos) {
                habitaciones.add(mapper.toEntity(data));
            }
            return habitaciones;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void actualizar(Habitacion habitacion) {

    }
    public void eliminarPorId(int id) {

    }
}
