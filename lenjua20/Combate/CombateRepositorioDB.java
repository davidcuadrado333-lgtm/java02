package vic.infraestructura;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import vic.dominio.Combate;
import vic.dominio.Configuracion;

public class CombateRepositorioDB implements CombateRepositorio {
    // Atributos
    private String DBUrl;
    private String DBUser;
    private String DBPassword;

    private String sqlConsulta = "select promotora, id, evento, precio, asientos, fechaCombate from combate";
    private String sqlConsultaPorCodigo = "select 1 from combate where id=?;";
    private String sqlInsert = "insert into combate (promotora, id, evento, precio, asientos, fechaCombate) values (?, ?, ?, ?, ?, ?);";
    
    // Constructor
    public CombateRepositorioDB(Configuracion config) {
        this.DBUrl = config.getDBUrl();
        this.DBUser = config.getDBUser();
        this.DBPassword = config.getDBPass();
    }

    // Métodos
    //Consulta todos los 
    @Override
    public List<Combate> obtener() {
        List<Combate> lista = new ArrayList<>();
        try {
            // Conectarnos a la base de datos y crear un cursor
            Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            Statement stm = conn.createStatement();
            ResultSet res = stm.executeQuery(sqlConsulta);

            while (res.next()) {
                Combate combate = new Combate(
                    res.getString("promotora"),
                    res.getString("id"),
                    res.getString("evento"),
                    res.getDouble("precio"),
                    res.getInt("asientos"),
                    res.getString("fechaCombate")
                );
                lista.add(combate);
            }
            return lista;
        } 
        catch (Exception e) {
            String mensaje = "Error al leer base de datos: " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }

    //Consulta si existe un combate en la tabla combate con el id que se pasa como parámetro
    private boolean existe(String id) {
        try{
            Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            PreparedStatement stm = conn.prepareStatement(sqlConsulta + " where id=?");
            stm.setString(1, id);
            ResultSet res = stm.executeQuery();

            return res.next();
        }
        catch (Exception e) {
            String mensaje = "Error al consultar si existe un id en la base: " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }
    //Operacion de insert a la tabla combate
    public boolean grabar(Combate combate) {
        //Validar si ya existe el id de combate en la tabla combate
        if (existe(combate.getId())) {
            throw new RuntimeException("El combate con id " + combate.getId() + " ya existe en la base de datos.");
    }
        try {
            Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            PreparedStatement stm = conn.prepareStatement(sqlInsert);
            stm.setString(1, combate.getPromotora());
            stm.setString(2, combate.getId());
            stm.setString(3, combate.getEvento());
            stm.setDouble(4, combate.getPrecio());
            stm.setInt(5, combate.getAsientos());
            stm.setString(6, Date.valueOf(combate.getFechaCombate()).toString());

            int filasAfectadas = stm.executeUpdate();
            return filasAfectadas > 0;
        } 
        catch (Exception e) {
            String mensaje = "Error al insertar en la base de datos: " + e.getMessage();
            throw new RuntimeException(mensaje, e);

}
