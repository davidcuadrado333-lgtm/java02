package vic.infraestructura;

import vic.dominio.Combate;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CombateRepositorioJSON implements CombateRepositorio{
    
    private String nombreArchivo;

    public CombateRepositorioJSON(String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Combate> getAll(){
        try{
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Combate> lista = new ArrayList<>();
            for (JsonElement elemento : datos){
                JsonObject fila = elemento.getAsJsonObject();
                String promotora = fila.get("promotora").getAsString();
                String id = fila.get("id").getAsString();
                String evento = fila.get("evento").getAsString();
                double precio = fila.get("precio").getAsDouble();
                int asientos = fila.get("asientos").getAsInt();
                String fechaCombate = fila.get("fechaCombate").getAsString();

                Combate combate = new Combate(
                    promotora,
                    id,
                    evento,
                    precio,
                    asientos,
                    fechaCombate
                );
                lista.add(combate);
            }
            return lista;
        } catch (Exception e){
            String mensaje = "Error al leer archivo JSON: " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }

    @Override
    public boolean grabar(Combate combate){
     //TODO: Implementar la lógica para guardar un combate en el archivo JSON
     return true;
    }
}