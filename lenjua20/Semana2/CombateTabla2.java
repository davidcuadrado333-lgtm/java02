package vic.presentacion;

import vic.dominio.Medicina;

import java.util.List;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class MedicinaTabla {
    // Atributos
    private JScrollPane panel;
    public JTable getTabla(){return tabla;}
    private List<Medicina> lista;

    // Constructores
    public MedicinaTabla(List<Medicina> lista) {
        this.lista = lista;
        // Configurar las columnas para la tabla
        String[] columnas = {
            
            "Id",
            "Nombre",
            "Precio",
            "Stock",
            "Laboratorio",
            "Vencimiento"
        };
        // Configuracion del modelo de datos para la tabla
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        for (Medicina medicina : lista) {
            Object[] fila = {
                
                medicina.getId(),
                medicina.getNombre(),
                medicina.getPrecio(),
                medicina.getStock(),
                medicina.getLaboratorio(),
                medicina.getFechaVencimiento()
            };
                        
            modelo.addRow(fila);
        }
        // Creacion de la tabla
        this.tabla = new JTable(modelo);
        panel = new JScrollPane(tabla);
    }
    // Metodos
    public JScrollPane getPanel(){return panel;}
    public JTable getTabla()(return tabla;)
    public Medicina getMedicinaSeleccionada(){
        int fila = tabla.getSelectedRow();
        if (fila == -1) return null;
        int indice = tabla.convertRowIndexToModel(fila);

        return lista.get(indice);
    }
}