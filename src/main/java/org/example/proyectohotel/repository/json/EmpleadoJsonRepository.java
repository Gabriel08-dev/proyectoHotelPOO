package org.example.proyectohotel.repository.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.proyectohotel.domain.entities.Empleado;
import org.example.proyectohotel.repository.dto.EmpleadoData;
import org.example.proyectohotel.repository.interfaces.EmpleadoRepository;
import org.example.proyectohotel.repository.interfaces.HotelRepository;
import org.example.proyectohotel.repository.mapper.EmpleadoMapper;
import org.example.proyectohotel.utils.LocalDateAdapter;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

public class EmpleadoJsonRepository implements EmpleadoRepository {
    private static final Path FILE_PATH = Path.of("data", "empleados.json");
    private static Gson gson = new GsonBuilder().setPrettyPrinting().registerTypeAdapter(LocalDate.class, new LocalDateAdapter()).create();
    private final EmpleadoMapper mapper;
    public EmpleadoJsonRepository(HotelRepository hotelRepository) {
        this.mapper = new EmpleadoMapper(hotelRepository);
    }
    private ArrayList<EmpleadoData> leerDatos() throws IOException {
        if(Files.notExists(FILE_PATH)) {
            return new ArrayList<>();
        }
        String json = Files.readString(FILE_PATH, StandardCharsets.UTF_8);
        if (json.isBlank()) {
            return new ArrayList<>();
        }
        Type tipoLista = new TypeToken<ArrayList<EmpleadoData>>() {}.getType();
        ArrayList<EmpleadoData> datos = gson.fromJson(json, tipoLista);
        return datos != null ? datos : new ArrayList<>();
    }
    private void guardarDatos(ArrayList<EmpleadoData> datos) throws IOException {
        Files.createDirectories(FILE_PATH.getParent());
        String json = gson.toJson(datos);
        Files.writeString(FILE_PATH, json, StandardCharsets.UTF_8);
    }
    public void guardar(Empleado empleado) {
        try {
            ArrayList<EmpleadoData> datos = leerDatos();
            EmpleadoData data = mapper.toData(empleado);
            for (EmpleadoData existing : datos) {
                if (existing.id == data.id) {
                    throw new IllegalArgumentException("Ya existe un empleado con el ID: " + data.id);
                }
            }
            datos.add(data);
            guardarDatos(datos);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public Empleado buscarPorId(int id) {
        try {
            ArrayList<EmpleadoData> datos = leerDatos();
            for(EmpleadoData data: datos) {
                if (data.id == id) {
                    return mapper.toEntity(data);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al leer archivo: " + e);
        }
        return null;
    }
    public ArrayList<Empleado> listar() {
        try{
            ArrayList<EmpleadoData> datos = leerDatos();
            ArrayList<Empleado> empleados = new ArrayList<>();
            for(EmpleadoData data: datos) {
                empleados.add(mapper.toEntity(data));
            }
            return empleados;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void actualizar(Empleado empleado) {
        try {
            boolean encontrada = false;
            ArrayList<EmpleadoData> data = leerDatos();
            for (int i = 0; i < data.size(); i++) {
                if (data.get(i).id == empleado.getId()) {
                    data.set(i, mapper.toData(empleado));
                    encontrada = true;
                    break;
                }
            }
            if (encontrada) {
                guardarDatos(data);
            } else {
                throw new IllegalArgumentException("No existe un empleado con ese ID.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void eliminarPorId(int id) {
        try {
            ArrayList<EmpleadoData> datos = leerDatos();
            boolean existe = false;
            for (EmpleadoData data: datos) {
                if(data.id == id) {
                    existe = true;
                    datos.remove(data);
                    break;
                }
            }
            if (existe) {
                guardarDatos(datos);
            } else {
                throw new IllegalArgumentException("No existe un empleado con ese ID.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
