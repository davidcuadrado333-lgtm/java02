package vic.aplicacion;

import vic.infraestructura.CombateRepositorioTXT;
import vic.infraestructura.CombateRepositorioJSON;
import vic.infraestructura.CombateRepositorio;

public class CombateRepositorioFactory{

    public static CombateRepositorio get(String tipo, String archivo){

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

}