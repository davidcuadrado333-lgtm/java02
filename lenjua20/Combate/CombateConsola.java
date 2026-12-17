package vic.presentacion;

import vic.dominio.Combate;
import java.util.List;

public class CombateConsola{
    public void mostrar(List<Combate> lista){
        int contador = 1;
        for (Combate combate : lista){
            System.out.println(contador + " - " + combate.getPromotora() + " - " + combate.getId() + " - " + combate.getEvento() + " - " + combate.getPrecio() + " - " + combate.getAsientos() + " - " + combate.getFechaCombate());
            contador++;
        }
    }
}
