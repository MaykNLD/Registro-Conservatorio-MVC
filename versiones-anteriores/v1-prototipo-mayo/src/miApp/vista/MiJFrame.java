package miApp.vista;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import miApp.modelo.Personas;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.JSpinner;
import javax.swing.JComboBox;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;

public class MiJFrame extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	//   --ATRIBUTOS--
	private JPanel contentPane;
	//nombre
	private JLabel nombreUsuario;
	private JTextField nombreTextField;
	//apellidos
	private JLabel apellidoUsuario;
	private JTextField apellidoTextField;
	//edad
	private JLabel edadUsuario;
	private JSpinner spinnerEdad;
	//Lista modelo
	private DefaultListModel<Personas> listModel;//cambiar despues si no funciona
	//nivel
	private JLabel nivelUsuario;
	private JComboBox<String> nivelBox;
	//instrumentos
	private JLabel instrumentoUsuario;
	private JComboBox<String> instrumentosBox;
	//boton mostrar datos
	private JButton btnMostrarDatos;
	//boton guardar datos
	private JButton btnGuardarDatos;
	//boton modificar datos-
	private JButton btnModificar;
	//boton eliminar datos
	private JButton btnEliminar;
	//JLIST
	private JList<Personas> jLst;
	//dni
	private JTextField dniTextField;
	private JLabel dniUsuario;
	//ayios experiencia
	private JTextField anyiosExpTextField;
	private JLabel ayiosExpUsuario;
	//boton Test
	private JButton btnTest;
	JScrollPane scrollLista;
	//
	
	//   --GET--
	//--
	public JPanel getContentPanel() {
		return contentPane;
	}
	public JTextField getNombreTextField() {
		return nombreTextField;
	}
	//--
	public JTextField getApellidoTextField() {
		return apellidoTextField;
	}
	//--
	public JSpinner getSpinnerEdad() {
		return spinnerEdad;
	}
	
	//--
	public JComboBox<String> getNivelBox() {
		return nivelBox;
	}
	//--
	public JComboBox<String> getInstrumentosBox() {
		return instrumentosBox;
	}
	//--
	public JButton getBtnGuardarDatos() {
		return btnGuardarDatos;
	}
	//--
	public JButton getBtnMostrarDatos() {
		return btnMostrarDatos;
	}
	//--
	public JButton getBtnModificar() {
		return btnModificar;
	}
	//--
	public JButton getBtnEliminar() {
		return btnEliminar;
	}
	//--
	public JTextField getDniTextField() {
		return dniTextField;
	}
	//--
	public JTextField getAnyiosExpTextField() {
		return anyiosExpTextField;
	}
	//--
	public JButton getBtnTest() {
		return btnTest;
	}
	//--
	public JList<Personas> getJListVista() {
		return jLst;
	}
	//--	
	public DefaultListModel<Personas> getListModel() {
		return listModel;
	}

	/**
	 * Create the frame.
	 */
	public MiJFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 734, 322);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panelInicio = new JPanel();
		panelInicio.setBounds(10, 10, 700, 29);
		contentPane.add(panelInicio);
		panelInicio.setLayout(null);
		
		JLabel Titulo = new JLabel("Conservatorio Ron Damon");
		Titulo.setFont(new Font("Arial", Font.BOLD, 20));
		Titulo.setHorizontalAlignment(SwingConstants.CENTER);
		Titulo.setBounds(231, 0, 258, 23);
		panelInicio.add(Titulo);
		
		JPanel panelRegistro = new JPanel();
		panelRegistro.setBounds(10, 39, 700, 241);
		contentPane.add(panelRegistro);
		panelRegistro.setLayout(null);
		
		//Nombre de usario al registro
		nombreUsuario = new JLabel("Nombre");
		nombreUsuario.setBackground(Color.DARK_GRAY);
		nombreUsuario.setForeground(Color.BLACK);
		nombreUsuario.setBounds(40, 10, 98, 18);
		panelRegistro.add(nombreUsuario);
		
		nombreTextField = new JTextField();
		nombreTextField.setBounds(37, 39, 145, 19);
		panelRegistro.add(nombreTextField);
		nombreTextField.setColumns(10);
		
		//Apellidos de ususario al registrar
		apellidoUsuario = new JLabel("Apellidos");
		apellidoUsuario.setBounds(192, 11, 95, 17);
		panelRegistro.add(apellidoUsuario);
				
		apellidoTextField = new JTextField();
		apellidoTextField.setBounds(192, 39, 137, 19);
		panelRegistro.add(apellidoTextField);
		apellidoTextField.setColumns(10);
		
		//Edad de usuario
		edadUsuario = new JLabel("Edad");
		edadUsuario.setForeground(Color.BLACK);
		edadUsuario.setBackground(Color.DARK_GRAY);
		edadUsuario.setBounds(268, 68, 61, 18);
		panelRegistro.add(edadUsuario);
		
		spinnerEdad = new JSpinner();
		spinnerEdad.setBounds(268, 96, 61, 20);
		panelRegistro.add(spinnerEdad);
		
		//Nivel de usuario
		nivelUsuario = new JLabel("Nivel");
		nivelUsuario.setForeground(Color.BLACK);
		nivelUsuario.setBackground(Color.DARK_GRAY);
		nivelUsuario.setBounds(37, 135, 292, 18);
		panelRegistro.add(nivelUsuario);
		
		nivelBox = new JComboBox<String>();
		nivelBox.setBounds(151, 134, 178, 21);
		panelRegistro.add(nivelBox);
		
		//Instrumento a elegir
		instrumentoUsuario = new JLabel("Instrumento");
		instrumentoUsuario.setForeground(Color.BLACK);
		instrumentoUsuario.setBackground(Color.DARK_GRAY);
		instrumentoUsuario.setBounds(37, 163, 292, 19);
		panelRegistro.add(instrumentoUsuario);
		
		instrumentosBox = new JComboBox<String>();
		instrumentosBox.setBounds(151, 165, 178, 21);
		panelRegistro.add(instrumentosBox);
		
		//Boton Guardar
		btnGuardarDatos = new JButton("Guardar");
		btnGuardarDatos.setBounds(111, 208, 107, 21);
		panelRegistro.add(btnGuardarDatos);
		
		//Boton Datos
		btnMostrarDatos = new JButton("Datos");
		btnMostrarDatos.setBounds(423, 208, 107, 21);
		panelRegistro.add(btnMostrarDatos);
		
		//Boton Modificar
		btnModificar = new JButton("Modificar");
		btnModificar.setBounds(584, 25, 85, 21);
		panelRegistro.add(btnModificar);
		
		//Boton Eliminar
		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(584, 56, 85, 21);
		panelRegistro.add(btnEliminar);
		
		//JList
		jLst = new JList<Personas>();
		jLst.setBounds(371, 12, 203, 170);
		panelRegistro.add(jLst);
//		scrollLista = new JScrollPane();
//		scrollLista.setBounds(20, 120,220, 80);
//		scrollLista.setViewportView(jLst);
		
		//Dni usuario
		dniUsuario = new JLabel("DNI");
		dniUsuario.setBounds(40, 68, 52, 18);
		panelRegistro.add(dniUsuario);
		
		dniTextField = new JTextField();
		dniTextField.setBounds(37, 96, 101, 19);
		panelRegistro.add(dniTextField);
		dniTextField.setColumns(10);
		
		//Anyios de experincia
		ayiosExpUsuario = new JLabel("Ayios Experiencia");
		ayiosExpUsuario.setBounds(148, 68, 85, 13);
		panelRegistro.add(ayiosExpUsuario);
		
		anyiosExpTextField = new JTextField();
		anyiosExpTextField.setBounds(148, 96, 96, 19);
		panelRegistro.add(anyiosExpTextField);
		anyiosExpTextField.setColumns(10);
		
		//Boton TEST Opcional
		btnTest = new JButton("Test");
		btnTest.setBounds(584, 147, 85, 21);
		panelRegistro.add(btnTest);
		
		
		
	}
	
	
}
