package vic.infraestructura;

import java.util.List;
import vic.dominio.Combate;

public interface CombateRepositorio {
    public List<Combate> getAll();
    public boolean grabar(Combate combate);
}
