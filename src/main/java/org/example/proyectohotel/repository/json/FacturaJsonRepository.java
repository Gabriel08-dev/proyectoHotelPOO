package org.example.proyectohotel.repository.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.proyectohotel.domain.entities.Factura;
import org.example.proyectohotel.repository.dto.FacturaData;
import org.example.proyectohotel.repository.interfaces.FacturaRepository;
import org.example.proyectohotel.repository.mapper.FacturaMapper;
import org.example.proyectohotel.utils.LocalDateAdapter;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

public class FacturaJsonRepository implements FacturaRepository {
    private static final Path FILE_PATH = Path.of("data", "facturas.json");
    private static Gson gson = new GsonBuilder().setPrettyPrinting().registerTypeAdapter(LocalDate.class, new LocalDateAdapter()).create();
    private final FacturaMapper mapper = new FacturaMapper();
    private ArrayList<FacturaData> leerDatos() throws IOException {
        if(Files.notExists(FILE_PATH)) {
            return new ArrayList<>();
        }
        String json = Files.readString(FILE_PATH, StandardCharsets.UTF_8);
        if (json.isBlank()) {
            return new ArrayList<>();
        }
        Type tipoLista = new TypeToken<ArrayList<FacturaData>>() {}.getType();
        ArrayList<FacturaData> datos = gson.fromJson(json, tipoLista);
        return datos != null ? datos : new ArrayList<>();
    }
    private void guardarDatos(ArrayList<FacturaData> datos) throws IOException {
        Files.createDirectories(FILE_PATH.getParent());
        String json = gson.toJson(datos);
        Files.writeString(FILE_PATH, json, StandardCharsets.UTF_8);
    }
    public void guardar(Factura factura) {
        try {
            ArrayList<FacturaData> datos = leerDatos();
            FacturaData data = mapper.toData(factura);
            for (FacturaData existing : datos) {
                if (existing.id == data.id) {
                    throw new IllegalArgumentException("Ya existe una factura con el ID: " + data.id);
                }
            }
            datos.add(data);
            guardarDatos(datos);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public Factura buscarPorId(int id) {
        try {
            ArrayList<FacturaData> datos = leerDatos();
            for(FacturaData data: datos) {
                if (data.id == id) {
                    return mapper.toEntity(data);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al leer archivo: " + e);
        }
        return null;
    }
    public ArrayList<Factura> listar() {
        try{
            ArrayList<FacturaData> datos = leerDatos();
            ArrayList<Factura> facturas = new ArrayList<>();
            for(FacturaData data: datos) {
                facturas.add(mapper.toEntity(data));
            }
            return facturas;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void actualizar(Factura factura) {
        try {
            boolean encontrada = false;
            ArrayList<FacturaData> data = leerDatos();
            for (int i = 0; i < data.size(); i++) {
                if (data.get(i).id == factura.getId()) {
                    data.set(i, mapper.toData(factura));
                    encontrada = true;
                    break;
                }
            }
            if (encontrada) {
                guardarDatos(data);
            } else {
                throw new IllegalArgumentException("No existe una factura con ese ID.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void eliminarPorId(int id) {
        try {
            ArrayList<FacturaData> datos = leerDatos();
            boolean existe = false;
            for (FacturaData data: datos) {
                if(data.id == id) {
                    existe = true;
                    datos.remove(data);
                    break;
                }
            }
            if (existe) {
                guardarDatos(datos);
            } else {
                throw new IllegalArgumentException("No existe una factura con ese ID.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
