package vic.presentacion;

import vic.dominio.Combate;

import java.util.List;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class CombateTabla {
    // Atributos
    private JScrollPane panel;
    private JTable tabla;
    private List<Combate> lista;

    // Constructores
    public CombateTabla(List<Combate> lista) {
        this.lista = lista;

        // Configurar las columnas para la tabla
        String[] columnas = {
            "Id",
            "Peleador 1",
            "Peleador 2",
            "Fecha",
            "Resultado",
            "Evento"
        };

        // Configuracion del modelo de datos para la tabla
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        for (Combate combate : lista) {
            Object[] fila = {
                combate.getId(),
                combate.getPeleador1(),
                combate.getPeleador2(),
                combate.getFecha(),
                combate.getResultado(),
                combate.getEvento()
            };

            modelo.addRow(fila);
        }

        // Creacion de la tabla
        this.tabla = new JTable(modelo);
        panel = new JScrollPane(tabla);
    }

    // Metodos
    public JScrollPane getPanel() { return panel; }

    public JTable getTabla() { return tabla; }

    public Combate getCombateSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) return null;
        int indice = tabla.convertRowIndexToModel(fila);

        return lista.get(indice);
    }
}
