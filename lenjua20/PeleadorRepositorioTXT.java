package vic.infraestructura;

import vic.dominio.Peleador;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PeleadorRepositorioTXT{
    private String nombreArchivo;

    public PeleadorRepositorioTXT(String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }

    public List<Peleador> obtener(){
        try{
            List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));
            List<Peleador> lista = new ArrayList<>();
            for (String fila : contenido){
                String[] campos = fila.split(";");
                String cedula = campos[0];
                String nombre = campos[1];
                String disciplina = campos[2];

                Peleador peleador = new Peleador(cedula, nombre, disciplina);
                lista.add(peleador);
            }
            return lista;
        } catch (Exception e){
            String mensaje = "Error al leer archivo TXT: " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }
}
