package vic.presentacion;

import vic.dominio.Peleador;
import java.util.List;

public class PeleadorConsola{
    public void mostrar(List<Peleador> lista){
        int contador = 1;
        for (Peleador peleador : lista){
            System.out.println(contador + " - " + peleador.getCedula() + " - " + peleador.getNombre() + " - " + peleador.getDisciplina());
            contador++;
        }
    }
}
