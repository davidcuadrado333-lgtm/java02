package vic.app;

import vic.infraestructura.CombateRepositorioJSON;
import vic.infraestructura.CombateRepositorioTXT;
import vic.infraestructura.PeleadorRepositorioJSON;
import vic.infraestructura.PeleadorRepositorioTXT;
import vic.presentacion.CombateConsola;
import vic.presentacion.CombateVentana;
import vic.presentacion.PeleadorConsola;
import java.util.List;
import java.util.Scanner;

public class App{
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        System.out.print("Tipo de archivo (txt/json): ");
        String tipoArchivo = teclado.nextLine();
        System.out.print("Que desea ver? (peleador/combate): ");
        String tipoEntidad = teclado.nextLine();

        switch (tipoArchivo){
            case "txt":
                if (tipoEntidad.equals("peleador")){
                    PeleadorRepositorioTXT repo = new PeleadorRepositorioTXT("datosPeleadores.txt");
                    List<vic.dominio.Peleador> lista = repo.obtener();
                    PeleadorConsola consola = new PeleadorConsola();
                    consola.mostrar(lista);
                } else {
                    CombateRepositorioTXT repo = new CombateRepositorioTXT("datosCombates.txt");
                    List<vic.dominio.Combate> lista = repo.obtener();
                    CombateConsola consola = new CombateConsola();
                    consola.mostrar(lista);
                }
                break;
            case "json":
                if (tipoEntidad.equals("peleador")){
                    PeleadorRepositorioJSON repo = new PeleadorRepositorioJSON("datosPeleadores.json");
                    List<vic.dominio.Peleador> lista = repo.obtener();
                    PeleadorConsola consola = new PeleadorConsola();
                    consola.mostrar(lista);
                } else {
                    CombateRepositorioJSON repo = new CombateRepositorioJSON("datosCombates.json");
                    List<vic.dominio.Combate> lista = repo.obtener();
                    CombateVentana ventana = new CombateVentana("Tabla de combates", 900, 400);
                    ventana.show(lista);
                }
                break;
            default:
                throw new RuntimeException("El tipo de archivo no esta soportado");
        }
    }
}
