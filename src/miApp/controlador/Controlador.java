package miApp.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SpinnerNumberModel;

import miApp.modelo.IModeloSwing;
import miApp.modelo.Persona;
import miApp.vista.VistaPrincipal;

/**
 * Controller layer of the Conservatorio MVC application.
 *
 * <p>Mediates between the Swing view ({@link VistaPrincipal}) and the
 * persistence model ({@link IModeloSwing}). All user interactions (button
 * clicks, combo-box selections) are routed here and translated into model
 * operations.
 *
 * <p>Responsibilities:
 * <ul>
 *   <li>Wire UI event listeners to action methods</li>
 *   <li>Read form data and validate before passing to the model</li>
 *   <li>Refresh the view after any data change</li>
 * </ul>
 *
 * @author  Michael Lascano
 * @version 1.2.0
 * @see IModeloSwing
 */
public class Controlador implements ActionListener {

    // ── Dependencies (injected via constructor) ────────────────────────────────
    private final VistaPrincipal vista;
    private final IModeloSwing   modelo;

    // ── UI model helpers ──────────────────────────────────────────────────────
    private DefaultListModel<Persona> lstModel = new DefaultListModel<>();
    private final SpinnerNumberModel  spinEdad = new SpinnerNumberModel();

    // ── Constructor ───────────────────────────────────────────────────────────

    /**
     * Initialises the controller: wires all listeners and populates
     * the combo-boxes with their predefined options.
     *
     * @param vista   the main Swing window
     * @param modelo  the data-access model (interface — any implementation works)
     */
    public Controlador(VistaPrincipal vista, IModeloSwing modelo) {
        this.vista  = vista;
        this.modelo = modelo;

        configurarSpinnerEdad();
        configurarComboBoxInstrumentos();
        configurarComboBoxNivel();
        registrarListeners();
    }

    // ── Setup helpers ─────────────────────────────────────────────────────────

    /** Constrains the age spinner to a valid human-age range [0, 100]. */
    private void configurarSpinnerEdad() {
        spinEdad.setMinimum(0);
        spinEdad.setMaximum(100);
        vista.getSpinnerEdad().setModel(spinEdad);
    }

    /** Populates the instrument combo-box with the supported options. */
    private void configurarComboBoxInstrumentos() {
        vista.getInstrumentosBox().setModel(new DefaultComboBoxModel<>(
            new String[]{"Guitarra", "Piano", "Violin", "Chelo", "Flauta", "Acordeon"}
        ));
        vista.getInstrumentosBox().addActionListener(this);
    }

    /** Populates the skill-level combo-box with the supported options. */
    private void configurarComboBoxNivel() {
        vista.getNivelBox().setModel(new DefaultComboBoxModel<>(
            new String[]{"Principiante", "Intermedio", "Profesional"}
        ));
        vista.getNivelBox().addActionListener(this);
    }

    /** Attaches this controller as ActionListener to each button. */
    private void registrarListeners() {
        vista.getBtnGuardarDatos().addActionListener(this);
        vista.getBtnMostrarDatos().addActionListener(this);
        vista.getBtnModificar().addActionListener(this);
        vista.getBtnEliminar().addActionListener(this);
        vista.getBtnLimpiar().addActionListener(this);
    }

    // ── ActionListener ────────────────────────────────────────────────────────

    /** Routes button click events to the appropriate action method. */
    @Override
    public void actionPerformed(ActionEvent evento) {
        if (!(evento.getSource() instanceof JButton)) return;

        JButton boton = (JButton) evento.getSource();
        switch (boton.getText()) {
            case "Guardar":   guardar();      break;
            case "Datos":     mostrar();      break;
            case "Modificar": modificar();    break;
            case "Eliminar":  eliminar();     break;
            case "Limpiar":   limpiarLista(); break;
        }
    }

    // ── CRUD actions ──────────────────────────────────────────────────────────

    /**
     * Validates the form, creates a new student record and persists it.
     * Shows an error dialog if any required field is empty or invalid.
     */
    private void guardar() {
        Persona p = leerFormulario();
        if (p == null) return;

        modelo.crear(p);
        limpiarFormulario();
    }

    /** Loads all stored records from the model and renders them in the JList. */
    private void mostrar() {
        lstModel = new DefaultListModel<>();
        lstModel.addAll(modelo.leer());
        vista.getJListVista().setModel(lstModel);
    }

    /**
     * Updates the record currently selected in the JList with the form data.
     * Shows an error dialog if no record is selected.
     */
    private void modificar() {
        int indice = vista.getJListVista().getSelectedIndex();
        if (indice < 0) {
            JOptionPane.showMessageDialog(null,
                "Selecciona un alumno de la lista antes de modificar.",
                "Sin seleccion", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Persona p = leerFormulario();
        if (p == null) return;

        modelo.modificar(p, indice);
        mostrar();
    }

    /**
     * Deletes the record currently selected in the JList.
     * Shows an error dialog if no record is selected or DNI field is empty.
     */
    private void eliminar() {
        int indice = vista.getJListVista().getSelectedIndex();
        if (indice < 0) {
            JOptionPane.showMessageDialog(null,
                "Selecciona un alumno de la lista antes de eliminar.",
                "Sin seleccion", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String dni = vista.getDniTextField().getText().trim();
        if (dni.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                "Escribe el DNI del alumno a eliminar.",
                "Campo requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        modelo.eliminar(indice, dni);
        mostrar();
    }

    /** Clears the JList display (does not affect persisted data). */
    private void limpiarLista() {
        lstModel.removeAllElements();
    }

    // ── Form helpers ──────────────────────────────────────────────────────────

    /**
     * Reads all form fields and returns a {@link Persona} instance.
     * Returns {@code null} and shows an error dialog if any field is invalid.
     */
    private Persona leerFormulario() {
        String nombre    = vista.getNombreTextField().getText().trim();
        String apellido  = vista.getApellidoTextField().getText().trim();
        String dni       = vista.getDniTextField().getText().trim();
        String anosExpTxt= vista.getAnyiosExpTextField().getText().trim();
        String edad      = vista.getSpinnerEdad().getValue().toString();
        String nivel     = (String) vista.getNivelBox().getSelectedItem();
        String instrumento = (String) vista.getInstrumentosBox().getSelectedItem();

        if (nombre.isEmpty() || apellido.isEmpty() || dni.isEmpty() || anosExpTxt.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                "Por favor, completa todos los campos antes de continuar.",
                "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return null;
        }

        double anosExp;
        try {
            anosExp = Double.parseDouble(anosExpTxt);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                "El campo 'Anos de experiencia' debe ser un numero (ej. 3 o 1.5).",
                "Valor invalido", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        return new Persona(nombre, apellido, dni, anosExp, edad, nivel, instrumento);
    }

    /** Resets all text fields to their empty state after a save operation. */
    private void limpiarFormulario() {
        vista.getNombreTextField().setText("");
        vista.getApellidoTextField().setText("");
        vista.getDniTextField().setText("");
        vista.getAnyiosExpTextField().setText("");
    }
}
