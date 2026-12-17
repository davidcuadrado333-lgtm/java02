package vic.dominio;

import java.time.LocalDate;

public class Combate{
    private String promotora;
    private String id;
    private String evento;
    private double precio;
    private int asientos;
    private LocalDate fechaCombate;

    public Combate(String promotora, String id, String evento, double precio, int asientos, String fechaCombate){
        this.promotora = promotora;
        this.id = id;
        this.evento = evento;
        this.precio = precio;
        this.asientos = asientos;
        this.fechaCombate = LocalDate.parse(fechaCombate); // yyyy-MM-dd
    }

    public String getPromotora(){
        return promotora;
    }
    public String getId(){
        return id;
    }
    public String getEvento(){
        return evento;
    }
    public double getPrecio(){
        return precio;
    }
    public int getAsientos(){
        return asientos;
    }
    public LocalDate getFechaCombate(){
        return fechaCombate;
    }
}
