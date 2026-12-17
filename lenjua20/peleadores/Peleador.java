package vic.dominio;

public class Peleador{
    private String cedula;
    private String nombre;
    private String disciplina;

    public Peleador(String cedula, String nombre, String disciplina){
        this.cedula = cedula;
        this.nombre = nombre;
        this.disciplina = disciplina;
    }

    // Metodos get
    public String getCedula(){
        return this.cedula;
    }
    public String getNombre(){
        return this.nombre;
    }
    public String getDisciplina(){
        return this.disciplina;
    }
}
