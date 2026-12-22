package vic.presentacion;

import vic.dominio.Combate;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;

public class CombateFormulario {
    // Atributos
    private JPanel panel;
    private JTextField txtId;
    private JTextField txtPeleador1;
    private JTextField txtPeleador2;
    private JTextField txtFecha;
    private JTextField txtResultado;
    private JTextField txtEvento;

    // Constructores
    public CombateFormulario() {
        // Crear el par etiqueta-campo para cada atributo
        JLabel lblId = new JLabel("Id");
        JLabel lblPeleador1 = new JLabel("Peleador 1");
        JLabel lblPeleador2 = new JLabel("Peleador 2");
        JLabel lblFecha = new JLabel("Fecha");
        JLabel lblResultado = new JLabel("Resultado");
        JLabel lblEvento = new JLabel("Evento");

        this.txtId = new JTextField(12);
        this.txtPeleador1 = new JTextField(12);
        this.txtPeleador2 = new JTextField(12);
        this.txtFecha = new JTextField(12);
        this.txtResultado = new JTextField(12);
        this.txtEvento = new JTextField(12);

        // Para los botones del formulario
        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");

        // Crear y configurar el panel del formulario
        this.panel = new JPanel(new GridLayout(0, 2, 5, 5));

        // Agregar los campos y los botones al panel
        panel.add(lblId);
        panel.add(txtId);

        panel.add(lblPeleador1);
        panel.add(txtPeleador1);

        panel.add(lblPeleador2);
        panel.add(txtPeleador2);

        panel.add(lblFecha);
        panel.add(txtFecha);

        panel.add(lblResultado);
        panel.add(txtResultado);

        panel.add(lblEvento);
        panel.add(txtEvento);

        panel.add(btnGrabar);
        panel.add(btnBorrar);
    }

    // Metodos
    public JPanel getPanel() { return panel; }

    public void cargarDatos(Combate combate) {
        this.txtId.setText(String.valueOf(combate.getId()));
        this.txtPeleador1.setText(combate.getPeleador1());
        this.txtPeleador2.setText(combate.getPeleador2());
        this.txtFecha.setText(String.valueOf(combate.getFecha()));
        this.txtResultado.setText(combate.getResultado());
        this.txtEvento.setText(combate.getEvento());
    }
}
