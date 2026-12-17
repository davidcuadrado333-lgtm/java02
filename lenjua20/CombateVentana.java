package vic.presentacion;

import vic.dominio.Combate;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class CombateVentana{
    private String titulo;
    private int ancho;
    private int alto;

    // Constructor
    public CombateVentana(String titulo, int ancho, int alto){
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Metodos
    public void show(List<Combate> lista){
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Combate> lista){
        // Creacion de la ventana
        JFrame ventana = new JFrame(titulo);
        // Configuracion geometrica "no tocar"
        ventana.setSize(ancho, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        // Configurar las columnas :v
        String[] columnas = {
            "Promotora",
            "Id",
            "Evento",
            "Precio",
            "Asientos",
            "FechaCombate"
        };
        // Configuracion del modelo de datos para la tabla
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        for (Combate combate : lista){
            Object[] fila = {
                combate.getPromotora(),
                combate.getId(),
                combate.getEvento(),
                combate.getPrecio(),
                combate.getAsientos(),
                combate.getFechaCombate()
            };
            modelo.addRow(fila);
        }
        // Agregacion de la tabla a la ventana
        JTable tabla = new JTable(modelo);
        JScrollPane panel = new JScrollPane(tabla);
        ventana.add(panel);
        ventana.setVisible(true);
    }
}
