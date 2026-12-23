package vic.presentacion;

import vic.dominio.Medicina;

import javax.swing.JLabel;
import javax.swing.TextoField;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;
import java.awt.BorderLayout;

public class CombateFormulario {
    // Atributos
    private JPanel txtPanel;
    private JTextField txtId; 
    private JTextField txtPrecio; 
    private JTextField txtpromotora; 
    private JTextField txtevento;
    private JTextField txtFechaCombate;
    private JButton btnGrabar;
    // Constructores
    public CombateFormulario() {
        // Crear el par etiqueta-campo para cada atributo
        JLabel lblNombre = new JLabel("Id");
        JLabel lblPrecio = new JLabel("Precio");
        JLabel lblPromotora = new JLabel("promotora");
        JLabel lblEvento = new JLabel("evento");
        JLabel lblfechaCombate = new JLabel("Combate");

        this.txtId = new JTextField(12);
        this.txtpromotora = new JTextField(12);
        this.txtPrecio = new JTextField(12);
        this.txtevento = new JTextField(12);
        this.txtFechaCombate = new JTextField(12);

        // Para los botones del formulario
        this.btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");
        // Crear y configurar el panel del formulario
        this.panel = new JPanel(new BorderLayout(2, 5, 5));
        // Agregar los campos y los botones al panel
        panel.add(lblId);
        panel.add(txtId);

        panel.add(lblPrecio);
        panel.add(txtPrecio);

        panel.add(lblPromotora);
        panel.add(txtpromotora);

        panel.add(lblEvento);
        panel.add(txtevento);

        panel.add(lblFechaCombate);
        panel.add(txtFechaCombate);

        panel.add(btnGrabar);
        panel.add(btnBorrar);
    }
    // Metodos getters
    public JPanel getPanel() { return this.panel; }
    public JButton getBotonGuardar() { return this.btnGrabar; }
    //Metodos para cargar datos de combate en el formulario
    public void cargarDatos(Combate combate) {
        this.txtId.setText(String.valueOf(combate.getId()));
        this.txtpromotora.setText(combate.getPromotora());
        this.txtPrecio.setText(String.valueOf(combate.getPrecio()));
        this.txtevento.setText(combate.getEvento());
        this.txtFechaCombate.setText(String.valueOf(combate.getFechaCombate()));
        }
        //metodo para leer de los campos del formulario y crear un objeto Combate
        public Combate leerDatos() {
            Combate combate = new Combate(
                this.txtpromotora.getText(),
                this.txtId.getText(),
                this.txtevento.getText(),
                this.txtPrecio.getText(),
                this.txtAsientos.getText(),
                this.txtFechaCombate.getText()
            );
            return combate;
        }