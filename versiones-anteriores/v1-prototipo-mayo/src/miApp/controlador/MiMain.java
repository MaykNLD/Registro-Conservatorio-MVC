package miApp.controlador;

import miApp.modelo.MiModelo;
import miApp.vista.MiJFrame;
import java.awt.EventQueue;

public class MiMain {

	static MiJFrame vista;
	static MiControlador controlador;
	static MiModelo modelo;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					//creamos vista
					vista = new MiJFrame();
					//mostramos ventana
					vista.setVisible(true);
					//creamos modelo
					modelo = new MiModelo();
					//creamos controlador y asociamos a la vista
					controlador = new MiControlador(vista, modelo);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
}
