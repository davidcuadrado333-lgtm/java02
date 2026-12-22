package vic.aplicacion;

import vic.infraestructura.CombateRepositorioTXT;
import vic.infraestructura.CombateRepositorioJSON;
import vic.infraestructura.CombateRepositorioDB;
import vic.infraestructura.CombateRepositorio;
import vic.infraestructura.Configuracion;

public class CombateRepositorioFactory {

    public static CombateRepositorio get(String tipo, String archivo) {
        switch (tipo) {
            case "TXT" -> {
                return new CombateRepositorioTXT(archivo);
            }
            case "JSON" -> {
                return new CombateRepositorioJSON(archivo);
            }
            default -> {
                throw new RuntimeException("El tipo de archivo no esta contemplado");
            }
        }
    }

    public static CombateRepositorio get(Configuracion config) {
        switch (config.getTipoEntrada()) {
            case "TXT" -> {
                return new CombateRepositorioTXT(config.getArchivo());
            }
            case "JSON" -> {
                return new CombateRepositorioJSON(config.getArchivo());
            }
            case "DB" -> {
                return new CombateRepositorioDB(config);
            }
            default -> {
                throw new RuntimeException("El tipo de archivo no esta contemplado");
            }
        }
    }
}
