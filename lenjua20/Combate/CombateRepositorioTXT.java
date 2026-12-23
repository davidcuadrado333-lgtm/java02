package vic.infraestructura;

import vic.dominio.Combate;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CombateRepositorioTXT implements CombateRepositorio{
    private String nombreArchivo;

    public CombateRepositorioTXT(String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Combate> obtener(){
        try{
            List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));
            List<Combate> lista = new ArrayList<>();
            for (String fila : contenido){
                String[] campos = fila.split(";");
                String promotora = campos[0];
                String id = campos[1];
                String evento = campos[2];
                double precio = Double.parseDouble(campos[3]);
                int asientos = Integer.parseInt(campos[4]);
                String fechaCombate = campos[5];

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
            String mensaje = "Error al leer archivo TXT: " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }

    
    @Override
    public boolean grabar(Combate combate){
     //TODO: Implementar la lógica para guardar un combate en el archivo JSON
     return true;
    }
}