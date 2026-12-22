package vic;

import vic.dominio.Combate;
import vic.dominio.Configuracion;
import vic.infraestructura.CombateRepositorio;
import vic.aplicacion.CombateRepositorioFactory;
import vic.presentacion.CombateVentana;
import java.util.List;

public class App {
    public static void main(String[] args) {
        Configuracion config = new Configuracion();
        CombateRepositorio repo = CombateRepositorioFactory.get(config);
        List<Combate> lista = repo.obtener();
        CombateVentana ventana = new CombateVentana("Tabla de Combates", 600, 600);
        ventana.show(lista);
    }
}