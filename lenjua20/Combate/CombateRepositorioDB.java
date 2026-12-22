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

    // Constructor
    public CombateRepositorioDB(Configuracion config) {
        this.DBUrl = config.getDBUrl();
        this.DBUser = config.getDBUser();
        this.DBPassword = config.getDBPass();
    }

    // Métodos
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
        } catch (Exception e) {
            String mensaje = "Error al leer base de datos: " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }
}
