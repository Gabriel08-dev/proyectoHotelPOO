package org.example.proyectohotel.repository.json;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.repository.dto.HuespedData;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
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
    private static Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final HabitacionMapper mapper = new HabitacionMapper();
    //Leer Datos lo que hace es leer el archivo json y convertirlo en una lista de HabitacionData (JSON -> OBJETO)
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
    //Guardar Datos lo que hace es convertir la lista de HabitacionData en un JSON y guardarlo en el archivo (OBJETO -> JSON)
    //Siempre sobreescribirá el archivo, por lo que se debe leer primero, modificar la lista y luego guardarla
    private void guardarDatos(ArrayList<HabitacionData> datos) throws IOException {
        Files.createDirectories(FILE_PATH.getParent());
        String json = gson.toJson(datos);
        Files.writeString(FILE_PATH, json, StandardCharsets.UTF_8);
    }
    //Guarda una nueva habitación en el archivo JSON, para ello primero lee los datos existentes, agrega la nueva habitación y luego guarda la lista completa
    public void guardar(Habitacion habitacion) {
        try {
            ArrayList<HabitacionData> datos = leerDatos();
            HabitacionData data = mapper.toData(habitacion);
            datos.add(data);
            guardarDatos(datos);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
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
        try {
            ArrayList<HabitacionData> data = leerDatos();
            for (HabitacionData habitacionData: data) {
                if (habitacionData.id == habitacion.getId()) {
                    habitacionData.id = habitacion.getId();
                    habitacionData.numeroHabitacion = habitacion.getNumeroHabitacion();
                    habitacionData.piso = habitacion.getPiso();
                    habitacionData.tipoHabitacion = habitacion.getTiposHabitaciones().name();
                    habitacionData.estado = habitacion.getEstado().name();
                    habitacionData.cantidadPersonas = habitacion.getCantidadPersonas();
                    habitacionData.precioNoche = habitacion.getPrecioNoche();
                }
                guardarDatos(data);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void eliminarPorId(int id) {
        try {
            ArrayList<HabitacionData> datos = leerDatos();
            for (HabitacionData data: datos) {
                if(data.id == id) {
                    datos.remove(data);
                    guardarDatos(datos);
                    break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
