package miApp.vista;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JList;

import miApp.modelo.Persona;

import java.awt.Font;
import java.awt.Color;

/**
 * Main Swing window for the Conservatorio registration system.
 *
 * <p>Pure view layer: constructs and exposes UI components.
 * Contains zero business logic — all event handling is delegated
 * to {@link miApp.controlador.Controlador}.
 *
 * @author  Michael Lascano
 * @version 1.2.0
 */
public class VistaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    // ── Form fields ───────────────────────────────────────────────────────────
    private JPanel      contentPane;
    private JTextField  nombreTextField;
    private JTextField  apellidoTextField;
    private JSpinner    spinnerEdad;
    private JTextField  dniTextField;
    private JTextField  anyiosExpTextField;

    // ── Combo boxes ───────────────────────────────────────────────────────────
    private JComboBox<String> nivelBox;
    private JComboBox<String> instrumentosBox;

    // ── Buttons ───────────────────────────────────────────────────────────────
    private JButton btnGuardarDatos;
    private JButton btnMostrarDatos;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    // ── List ──────────────────────────────────────────────────────────────────
    private JList<Persona> jLst;

    // ── Getters ───────────────────────────────────────────────────────────────

    public JTextField          getNombreTextField()    { return nombreTextField; }
    public JTextField          getApellidoTextField()  { return apellidoTextField; }
    public JSpinner            getSpinnerEdad()        { return spinnerEdad; }
    public JComboBox<String>   getNivelBox()           { return nivelBox; }
    public JComboBox<String>   getInstrumentosBox()    { return instrumentosBox; }
    public JButton             getBtnGuardarDatos()    { return btnGuardarDatos; }
    public JButton             getBtnMostrarDatos()    { return btnMostrarDatos; }
    public JButton             getBtnModificar()       { return btnModificar; }
    public JButton             getBtnEliminar()        { return btnEliminar; }
    public JButton             getBtnLimpiar()         { return btnLimpiar; }
    public JTextField          getDniTextField()       { return dniTextField; }
    public JTextField          getAnyiosExpTextField() { return anyiosExpTextField; }
    public JList<Persona>      getJListVista()         { return jLst; }

    // ── Constructor ───────────────────────────────────────────────────────────

    /**
     * Builds and lays out all UI components.
     * No event listeners are registered here — that is the controller's job.
     */
    public VistaPrincipal() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 734, 322);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // ── Title panel ───────────────────────────────────────────────────────
        JPanel panelInicio = new JPanel();
        panelInicio.setBounds(10, 10, 700, 29);
        panelInicio.setLayout(null);
        contentPane.add(panelInicio);

        JLabel titulo = new JLabel("Conservatorio Ron Damon");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBounds(231, 0, 258, 23);
        panelInicio.add(titulo);

        // ── Registration panel ────────────────────────────────────────────────
        JPanel panelRegistro = new JPanel();
        panelRegistro.setBounds(10, 39, 700, 241);
        panelRegistro.setLayout(null);
        contentPane.add(panelRegistro);

        // Nombre
        JLabel nombreUsuario = new JLabel("Nombre");
        nombreUsuario.setForeground(Color.BLACK);
        nombreUsuario.setBounds(40, 10, 98, 18);
        panelRegistro.add(nombreUsuario);

        nombreTextField = new JTextField();
        nombreTextField.setBounds(37, 39, 145, 19);
        nombreTextField.setColumns(10);
        panelRegistro.add(nombreTextField);

        // Apellidos
        JLabel apellidoUsuario = new JLabel("Apellidos");
        apellidoUsuario.setBounds(192, 11, 95, 17);
        panelRegistro.add(apellidoUsuario);

        apellidoTextField = new JTextField();
        apellidoTextField.setBounds(192, 39, 137, 19);
        apellidoTextField.setColumns(10);
        panelRegistro.add(apellidoTextField);

        // DNI
        JLabel dniUsuario = new JLabel("DNI");
        dniUsuario.setBounds(40, 68, 52, 18);
        panelRegistro.add(dniUsuario);

        dniTextField = new JTextField();
        dniTextField.setBounds(37, 96, 101, 19);
        dniTextField.setColumns(10);
        panelRegistro.add(dniTextField);

        // Anos de experiencia
        JLabel ayiosExpUsuario = new JLabel("Anos Experiencia");
        ayiosExpUsuario.setBounds(148, 68, 110, 13);
        panelRegistro.add(ayiosExpUsuario);

        anyiosExpTextField = new JTextField();
        anyiosExpTextField.setBounds(148, 96, 96, 19);
        anyiosExpTextField.setColumns(10);
        panelRegistro.add(anyiosExpTextField);

        // Edad
        JLabel edadUsuario = new JLabel("Edad");
        edadUsuario.setForeground(Color.BLACK);
        edadUsuario.setBounds(268, 68, 61, 18);
        panelRegistro.add(edadUsuario);

        spinnerEdad = new JSpinner();
        spinnerEdad.setBounds(268, 96, 61, 20);
        panelRegistro.add(spinnerEdad);

        // Nivel
        JLabel nivelUsuario = new JLabel("Nivel");
        nivelUsuario.setForeground(Color.BLACK);
        nivelUsuario.setBounds(37, 135, 100, 18);
        panelRegistro.add(nivelUsuario);

        nivelBox = new JComboBox<>();
        nivelBox.setBounds(151, 134, 178, 21);
        panelRegistro.add(nivelBox);

        // Instrumento
        JLabel instrumentoUsuario = new JLabel("Instrumento");
        instrumentoUsuario.setForeground(Color.BLACK);
        instrumentoUsuario.setBounds(37, 163, 100, 19);
        panelRegistro.add(instrumentoUsuario);

        instrumentosBox = new JComboBox<>();
        instrumentosBox.setBounds(151, 165, 178, 21);
        panelRegistro.add(instrumentosBox);

        // JList wrapped in JScrollPane (MEJORA-002)
        jLst = new JList<>();
        JScrollPane scrollLista = new JScrollPane(jLst);
        scrollLista.setBounds(371, 12, 203, 170);
        panelRegistro.add(scrollLista);

        // Buttons
        btnGuardarDatos = new JButton("Guardar");
        btnGuardarDatos.setBounds(111, 208, 107, 21);
        panelRegistro.add(btnGuardarDatos);

        btnMostrarDatos = new JButton("Datos");
        btnMostrarDatos.setBounds(383, 208, 85, 21);
        panelRegistro.add(btnMostrarDatos);

        btnModificar = new JButton("Modificar");
        btnModificar.setBounds(584, 25, 85, 21);
        panelRegistro.add(btnModificar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(584, 56, 85, 21);
        panelRegistro.add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(489, 208, 85, 21);
        panelRegistro.add(btnLimpiar);
    }
}
