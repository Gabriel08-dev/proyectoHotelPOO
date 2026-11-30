package org.example.proyectohotel.repository.json;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import org.example.proyectohotel.repository.interfaces.HuespedRepository;
import org.example.proyectohotel.repository.dto.HabitacionData;
import org.example.proyectohotel.repository.dto.HuespedData;
import org.example.proyectohotel.repository.mapper.HabitacionMapper;
import org.example.proyectohotel.repository.mapper.HuespedMapper;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class HuespedJsonRepository implements HuespedRepository {
    private static final Path FILE_PATH = Path.of("data", "huespedes.json");
    private static Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final HuespedMapper mapper = new HuespedMapper();
    private ArrayList<HuespedData> leerDatos() throws IOException {
        if(Files.notExists(FILE_PATH)) {
            return new ArrayList<>();
        }
        String json = Files.readString(FILE_PATH, StandardCharsets.UTF_8);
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
            ArrayList<HuespedData> data = leerDatos();
            for (HuespedData huespedData: data) {
                if (huespedData.id == huesped.getId()) {;
                    huespedData.nombre = huesped.getNombre();
                    huespedData.correo = huesped.getCorreo();
                    huespedData.telefono = huesped.getTelefono();
                    huespedData.habitacionAsignadaId = huesped.getHabitacionAsignada().getId();
                    huespedData.metodoDePago = huesped.getMetodoDePago().name();
                }
                guardarDatos(data);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void eliminarPorId(int id) {
        try {
            ArrayList<HuespedData> data = leerDatos();
            for (int i = 0; i < data.size(); i++) {
                if (data.get(i).id == id) {
                    data.remove(i);
                    guardarDatos(data);
                    break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void guardar(Huesped huesped) {
        try {
            ArrayList<HuespedData> datos = leerDatos();
            HuespedData data = mapper.toData(huesped);
            datos.add(data);
            guardarDatos(datos);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}