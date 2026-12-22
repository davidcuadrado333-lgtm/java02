package vic.presentacion;

import vic.dominio.Medicina;

import javax.swing.JLabel;
import javax.swing.TextoField;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;
import java.awt.BorderLayout;

public class MedicinaFormulario {
    // Atributos
    private JPanel txtPanel;
    private JTextField txtId; 
    private JTextField txtNombre;
    private JTextField txtPrecio; 
    private JTextField txtStock; 
    private JTextField txtLaboratorio;
    private JTextField txtFechaVencimiento;
    // Constructores
    public MedicinaFormulario() {
        // Crear el par etiqueta-campo para cada atributo
        JLabel lblNombre = new JLabel("Id");
        JLabel lblNombre = new JLabel("Nombre");
        JLabel lblPrecio = new JLabel("Precio");
        JLabel lblStock = new JLabel("Stock");
        JLabel lblLaboratorio = new JLabel("Laboratorio");
        JLabel lblFechaVencimiento = new JLabel("Vencimiento");

        this.txtId = new JTextField(12);
        this.txtNombre = new JTextField(12);
        this.txtPrecio = new JTextField(12);
        this.txtStock = new JTextField(12);
        this.txtLaboratorio = new JTextField(12);
        this.txtFechaVencimiento = new JTextField(12);

        // Para los botones del formulario
        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");
        // Crear y configurar el panel del formulario
        this.panel = new JPanel(new BorderLayout(2, 5, 5));
        // Agregar los campos y los botones al panel
        panel.add(lblId);
        panel.add(txtId);

        panel.add(lblNombre);
        panel.add(txtNombre);

        panel.add(lblPrecio);
        panel.add(txtPrecio);

        panel.add(lblStock);
        panel.add(txtStock);

        panel.add(lblLaboratorio);
        panel.add(txtLaboratorio);

        panel.add(lblFechaVencimiento);
        panel.add(txtFechaVencimiento);

        panel.add(btnGrabar);
        panel.add(btnBorrar);
    }
    // Metodos
    public JPanel getPanel() { return panel; }

    public void cargarDatos(Medicina medicina){
        this.txtId.setText(medicina.getId());
        this.txtNombre.setText(medicina.getNombre());
        this.txtPrecio.setText(String.valueOf (medicina.getPrecio()));
        this.txtStock.setText(String.valueOf (medicina.getStock()));
        this.txtLaboratorio.setText(medicina.getLaboratorio());
        this.txtFechaVencimiento.setText(String.valueOf (medicina.getFechaVencimiento()));
        }

    }