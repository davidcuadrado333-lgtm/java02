package vic.presentacion;

import vic.dominio.Medicina;

import java.util.List;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class CombateTabla {
    // Atributos
    private JScrollPane panel;
    public JTable getTabla(){return tabla;}
    private List<Combate> lista;

    // Constructores
    public CombateTabla(List<Combate> lista) {
        this.lista = lista;
        // Configurar las columnas para la tabla
        String[] columnas = {
            
            "Id",
            "Promotora",
            "Precio",
            "Asientos",
            "Evento",
            "Fecha de Combate"
        };
        // Configuracion del modelo de datos para la tabla
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        for (Combate combate : lista) {
            Object[] fila = {
                
                combate.getId(),
                combate.getPromotora(),
                combate.getPrecio(),
                combate.getAsientos(),
                combate.getEvento(),
                combate.getFechaCombate()
            };
                        
            modelo.addRow(fila);
        }
        // Creacion de la tabla
        this.tabla = new JTable(modelo);
        panel = new JScrollPane(tabla);
    }
    // Metodos getters
    public JScrollPane getPanel(){return panel;}
    public JTable getTabla()(return tabla;)
    //metodo obtener el combate seleccionado por el usuario en la tabla
    public Combate getCombateSeleccionado(){
        int fila = tabla.getSelectedRow();
        if (fila == -1) return null;
        int indice = tabla.convertRowIndexToModel(fila);

        return lista.get(indice);
    }
    //Metodo para cargar los datos de la lista de combates en la tabla
    public void cargarDatos(List<Combate> lista) {
        this.tabla.clearSelection();
        this.lista = lista;
        DefaultTableModel modelo = (DefaultTableModel) this.tabla.getModel();
        modelo.setRowCount(0); 
        for (Combate combate : lista) {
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
    }
}