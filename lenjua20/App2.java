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
        List<Combate> lista = repo.getAll();
        CombateVentana ventana = new CombateVentana(repo, "Tabla de Combates", 600, 600);
        ventana.show(lista);
    }
}