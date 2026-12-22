package vic.dominio;

import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.*;

public class Configuracion {
    // Constantes
    private static String ARCHIVOCONFIG = "config.json";
    // Atributos
    private String tipoEntrada;
    private String nombreArchivo;
    private String tipoSalida;
    private String plantillaHTML;
    private String DBUrl;
    private String DBUser;
    private String DBPassword;
    // Constructor
    public Configuracion() {
        try {
            String contenido = Files.readString(Path.of(ARCHIVOCONFIG));
            JsonElement elemento = JsonParser.parseString(contenido);
            JsonObject fila = elemento.getAsJsonObject();
            this.tipoEntrada = fila.get("tipoEntrada").getAsString();
            this.nombreArchivo = fila.get("nombreArchivo").getAsString();
            this.tipoSalida = fila.get("tipoSalida").getAsString();
            this.plantillaHTML = fila.get("plantillaHTML").getAsString();
            this.DBUrl = fila.get("DBUrl").getAsString();
            this.DBUser = fila.get("DBUser").getAsString();
            this.DBPassword = fila.get("DBPassword").getAsString();
        } catch (Exception e) {
            String mensaje = "Error al leer el archivo de configuración";
            throw new RuntimeException(mensaje, e);
        }
    }
    // Métodos
    public String getTipoEntrada() { return tipoEntrada; }
    public String getNombreArchivo() { return nombreArchivo; }
    public String getTipoSalida() { return tipoSalida; }
    public String getPlantillaHTML() { return plantillaHTML; }
    public String getDBUrl() { return DBUrl; }
    public String getDBUser() { return DBUser; }
    public String getDBPass() { return DBPassword; }
}