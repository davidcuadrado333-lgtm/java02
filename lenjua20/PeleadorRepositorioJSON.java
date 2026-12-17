package vic.infraestructura;

import vic.dominio.Peleador;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PeleadorRepositorioJSON{
    private String nombreArchivo;

    public PeleadorRepositorioJSON(String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }

    public List<Peleador> obtener(){
        try{
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Peleador> lista = new ArrayList<>();
            for (JsonElement elemento : datos){
                JsonObject fila = elemento.getAsJsonObject();
                String cedula = fila.get("cedula").getAsString();
                String nombre = fila.get("nombre").getAsString();
                String disciplina = fila.get("disciplina").getAsString();

                Peleador peleador = new Peleador(cedula, nombre, disciplina);
                lista.add(peleador);
            }
            return lista;
        } catch (Exception e){
            String mensaje = "Error al leer archivo JSON: " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }
}
