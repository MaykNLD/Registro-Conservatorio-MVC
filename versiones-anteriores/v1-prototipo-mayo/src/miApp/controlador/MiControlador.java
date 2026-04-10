package miApp.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.SpinnerNumberModel;

import miApp.modelo.MiModelo;
import miApp.modelo.Personas;
import miApp.vista.MiJFrame;

public class MiControlador implements ActionListener{

	private MiJFrame vista;
	private MiModelo modelo;
	private Personas personasObjeto;
	private DefaultListModel<Personas> lstModelo;  

	private SpinnerNumberModel modeloSpinner = new SpinnerNumberModel();
	
	public MiControlador(MiJFrame vistaNueva, MiModelo modeloNuevo) {
		this.vista = vistaNueva;
		this.modelo = modeloNuevo;
		

		//Funcion botones
		btnDatosGenerales();
		//Usos de boxes
		boxDeInstrumentos();
		boxNivelPersona();
		//Usos Spinner edades
		spinnerEdadPersona();
		//Uso años de expericia
		
		//cargar datos usuario
//		cagarDatosUsario();
		
	}

	
	//Activar Edad con spinner
	private void spinnerEdadPersona() {
		
        modeloSpinner.setMaximum(100);
        modeloSpinner.setMinimum(0);
       
        vista.getSpinnerEdad().setModel(modeloSpinner);
	}
	
	/**
	 * Activar funcionalidades de botones
	 */
	private void btnDatosGenerales() {
		vista.getBtnGuardarDatos().addActionListener(this);
		vista.getBtnMostrarDatos().addActionListener(this);
		vista.getBtnModificar().addActionListener(this);
		vista.getBtnEliminar().addActionListener(this);
	}

	/**
	 * Activa el el JComboBox de niveles
	 */
	private void boxNivelPersona() {
		vista.getNivelBox().setModel(new DefaultComboBoxModel<String>(new String[] {"Principiante", "Intermedio", "Profesional"}));
//		vista.getNivelBox().addItem(new String[] = {"Principiante", "Intermedio", "Profesional"});
//		vista.getNivelBox().addItem("Principiante");
//		vista.getNivelBox().addItem("Intermedio");
//		vista.getNivelBox().addItem("Profesional");
		vista.getNivelBox().addActionListener(this);
	}
	
	/**
	 * Activa el el JComboBox de instrumentos
	 */
	private void boxDeInstrumentos() {
		vista.getInstrumentosBox().setModel(new DefaultComboBoxModel<String>(new String[] {"Guitarra", "Piano", "Violin", "Chelo", "Flauta", "Acordeon"}));
//		vista.getInstrumentosBox().addItem("Guitarra");
//		vista.getInstrumentosBox().addItem("Piano");
//		vista.getInstrumentosBox().addItem("Violin");
//		vista.getInstrumentosBox().addItem("Chelo");
//		vista.getInstrumentosBox().addItem("Flauta");
//		vista.getInstrumentosBox().addItem("Acordeon");
		vista.getInstrumentosBox().addActionListener(this);
	}
	
	/**
	 * Notificar de funcion a los botones
	 */
	@Override
	public void actionPerformed(ActionEvent evento) {
		if (evento.getSource() instanceof JButton) {
			
			JButton btnPulsado = (JButton) evento.getSource();
			
			switch(btnPulsado.getText()) {
			case "Guardar":
				notificarGuardar();
				break;
				
			case"Datos":
				
				notificarDatos();
				break;
				
			case"Modificar": 
				
				notificarModificar();
				break;
			
			case"Eliminar": 
				notificarEliminacion();
				
				break;
			
			}
		}
	}
	
	//GUARDAR
	private void notificarGuardar() {
		System.out.println("Guardar exitoso.");
		System.out.println("________________");
		
		comprobarCampos();
		vaciarTextField();
	}
	private void vaciarTextField() {
		vista.getNombreTextField().setText("");
		vista.getApellidoTextField().setText("");
		vista.getDniTextField().setText("");
		vista.getAnyiosExpTextField().setText("");
	}


	/**
	 * Compueba campso vacios a la hora de guardar datos
	 */
	private void comprobarCampos() {
		//Comprobar campos vacios
		boolean nombreVacio = vista.getNombreTextField().getText().equals("");
		boolean apellidoVacio = vista.getApellidoTextField().getText().equals("");	
		boolean dniVacio = vista.getDniTextField().getText().equals("");
		boolean ayiosExpVacios = vista.getAnyiosExpTextField().getText().equals("");
		boolean edadVacio = vista.getSpinnerEdad().getValue().hashCode() <= 3;
	
		boolean fueraDeRango = vista.getSpinnerEdad().getValue().hashCode() < 0 || vista.getSpinnerEdad().getValue().hashCode() >  100;		
				
//		if(nombreVacio) {
//			JOptionPane.showMessageDialog(vista, "El campo del nombre esta vacio.");
//		}
//		if(apellidoVacio) {
//			JOptionPane.showMessageDialog(vista, "El campo del apellido esta vacio.");
//		}
//		if(dniVacio) {
//			JOptionPane.showMessageDialog(vista, "El campo del DNI esta vacio.");
//		}
//		if(ayiosExpVacios) {
//			JOptionPane.showMessageDialog(vista, "El campo del ayios experiencia esta vacio.");
//		}
//		if(edadVacio) {
//			JOptionPane.showMessageDialog(vista, "El campo edad esta vacio.");
//		}
//		
//		
//		//Comprueba que no haya dni repetidos
//		boolean dniIgual = vista.getDniTextField().getText().equals(personasObjeto.getDni());
//		
//		if(dniIgual) {
//			JOptionPane.showMessageDialog(vista, "El DNI ya existe.");
//		}
//		
//		if(fueraDeRango) {
//			JOptionPane.showMessageDialog(vista, "El valor dado no puede se sale de los parametros aceptados.");
//		}
//		
//		
//		//Una vez comprobado acepta he inicia el guardado
//		if(!nombreVacio && !apellidoVacio && !dniVacio && !ayiosExpVacios && !edadVacio
//				&& !dniIgual && !fueraDeRango) {
//			
			cagarDatosUsario();
			modelo.cargar();
//		}
	}
	
	//MOSTRAR
	private void cagarDatosUsario() {
		String nombre = vista.getNombreTextField().getText();
		String apellido = vista.getApellidoTextField().getText();
		String dni = vista.getDniTextField().getText();
		String edad = vista.getSpinnerEdad().getValue().toString();
		String ayiosExp = vista.getAnyiosExpTextField().getText();
		double ayiosExpDouble = Double.parseDouble(ayiosExp);//usar para guardar
		String nivel = (String)vista.getNivelBox().getSelectedItem();
		String instrumento = (String)vista.getInstrumentosBox().getSelectedItem();

		personasObjeto = new Personas(nombre, apellido, dni, ayiosExpDouble, edad, nivel, instrumento);
		modelo.guardar(personasObjeto);

	}
	
	//MODIFICAR
	private void notificarModificar() {
		System.out.println("Modificacion exitosa.");
		modificaDatos();
	}
	
	private void modificaDatos() {
//		String nombre = vista.getNombreTextField().getText();
//		String apellido = vista.getApellidoTextField().getText();
//		String dni = vista.getDniTextField().getText();
//		String edad = vista.getSpinnerEdad().getValue().toString();
//		String ayiosExp = vista.getAnyiosExpTextField().getText();
//		double ayiosExpDouble = Double.parseDouble(ayiosExp);//usar para guardar
//		String nivel = (String)vista.getNivelBox().getSelectedItem();
//		String instrumento = (String)vista.getInstrumentosBox().getSelectedItem();
//
//		
//			personasObjeto = new Personas(nombre, apellido, dni, ayiosExpDouble, edad, nivel, instrumento);
//			
		int selectIndex = vista.getJListVista().getSelectedIndex();
		
		modelo.modificar(personasObjeto, selectIndex);
	}
	//MOSTRAR
	private void notificarDatos() {
		System.out.println("Mostrando datos.");
		mostrar();
	}
		
	private DefaultListModel<Personas> mostrar() {
	
		DefaultListModel<Personas> dLM = new DefaultListModel<Personas>();
		
		dLM.addAll(modelo.getLst());
		vista.getJListVista().setModel(dLM);
		
		
		return dLM;
	}
	
	private void notificarEliminacion() {
		System.out.println("Eliminacion exitosa.");
		eliminarPersona();
		mostrar();
		
	}
	
	public void eliminarPersona(){
		
		lstModelo = new DefaultListModel<Personas>();
		lstModelo = (DefaultListModel<Personas>) vista.getJListVista().getModel();
		String dni = vista.getDniTextField().getText();
		int selectIndex = vista.getJListVista().getSelectedIndex();

		modelo.eliminarPe(dni, selectIndex, lstModelo);
//		modelo.eliminarPersona(dni);
		
		
	}
}
