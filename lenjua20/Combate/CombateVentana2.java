package vic.presentacion;

import vic.dominio.Combate;
import vic.infraestructura.CombateRepositorio;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.BorderFactory;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.util.List;

public class CombateVentana implements CombateVista {
//atributos
    private CombateRepositorio repo;    
    private String titulo;
    private int ancho;
    private int alto;

    // Constructor
    public CombateVentana(CombateRepositorio repo, String titulo, int ancho, int alto){
        this.repo = repo;
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }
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
        //Crear combate tabla
        CombateTabla tabla = new CombateTabla(lista);
        //Crear el formulario
        CombateFormulario formulario = new CombateFormulario();
        //Configuracion de lista de vntas
        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);
        //Agregacion de la tabla a la ventana
        ventana.add(panelIzquierdo, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);
        
        // Configurar el evento click de la tabla de combates para cargar los datos en el formulario
        tabla.getTabla().getSelectionModel().addListSelectionListener(
            e -> {
                if (!e.getValueIsAdjusting()) {
                    Combate combate = tabla.getCombateSeleccionado();
                    if (combate != null) formulario.cargarDatos(combate);
        }
    }
);
//boton guardar del formulario para grabar los datos en la base de datos
formulario.getBotonGuardar().addActionListener(
    e -> {
        Combate combate = formulario.leerDatos();
        if (this.repo.grabar(combate)) {
            tabla.cargarDatos(this.repo.getAll());
        }
        JOptionPane.showMessageDialog(ventana, "Combate grabado correctamente", "Información");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(ventana, "Error al grabar el combate: ", "Error");
    }
);
   
    ventana.setVisible(true);

}
