package vic.aplicacion;

import vic.infraestructura.CombateRepositorioTXT;
import vic.infraestructura.CombateRepositorioJSON;
import vic.infraestructura.CombateRepositorioDB;
import vic.infraestructura.CombateRepositorio;
import vic.dominio.Configuracion;

public class CombateRepositorioFactory {
    public static CombateRepositorio get(Configuracion config) {
        switch (config.getTipoEntrada()) {
            case "TXT" -> { return new CombateRepositorioTXT(config); }
            case "JSON" -> { return new CombateRepositorioJSON(config); }
            case "DB" -> { return new CombateRepositorioDB(config); }
            default -> { throw new RuntimeException("El tipo de archivo no está contemplado"); }
        }
    }
}