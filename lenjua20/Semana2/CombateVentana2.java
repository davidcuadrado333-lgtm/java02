package vic.presentacion;

import vic.dominio.Combate;
import javax.swing.*;
import java.awt.BorderLayout;
import java.util.List;

public class CombateVentana {
    private String titulo;
    private int ancho;
    private int alto;

    // Constructor
    public CombateVentana(String titulo, int ancho, int alto) {
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Metodos
    public void show(List<Combate> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Combate> lista) {
        // Creacion de la ventana
        JFrame ventana = new JFrame(titulo);

        // Configuracion geometrica "no tocar"
        ventana.setSize(ancho, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Crear la tabla de combates
        CombateTabla tabla = new CombateTabla(lista);

        // Crear el formulario
        CombateFormulario formulario = new CombateFormulario();

        // Configuracion del panel izquierdo
        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);

        // Agregacion de la tabla a la ventana
        ventana.add(panelIzquierdo, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        // Configurar el evento click de la tabla de combates
        tabla.getTabla().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Combate combate = tabla.getCombateSeleccionado();
                if (combate != null) formulario.cargarDatos(combate);
            }
        });

        ventana.setVisible(true);
    }
}
