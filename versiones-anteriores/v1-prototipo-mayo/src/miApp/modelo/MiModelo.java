package miApp.modelo;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.List;

import javax.swing.DefaultListModel;

public class MiModelo implements IModeloSwing{
	//atributos
	private String path = ".\\datosPersonas\\personas.txt";
	private File f = new File(path);
	private List<Personas> lstPersonas = new ArrayList<Personas>();
//	private Personas persona;
	
	//constructor
	
	
	//get y set
	public List<Personas> getLst() {
		return lstPersonas;
	}

	@Override
	public void guardar(Personas p) {
		// TODO Auto-generated method stub
		lstPersonas.add(p);
//		cargar();
	}

	@Override
	public void modificar(Personas p, int selectIndex) {
		// TODO Auto-generated method stub
		Personas person = lstPersonas.get(selectIndex);
		person.setNombre(p.getNombre());
		person.setApellido(p.getApellido());
		person.setDni(p.getDni());
		person.setEdad(p.getEdad());
		person.setAyiosExp(p.getAyiosExp());
		person.setNivel(p.getNivel());
		person.setInstrumento(p.getInstrumento());
	}

	@Override
	public void eliminar(Personas p) {
		lstPersonas.remove(p.getDni().hashCode());
	}
	
	public void eliminarPe(String dni, int selectIndex, DefaultListModel<Personas> lstModelo) {

		if(selectIndex >= 0) {
			lstModelo.removeElement(selectIndex);
			
//			lstPersonas.remove(selectIndex);
			eliminarPersona(dni);
		}
}
	public void eliminarPersona(String dni) {

		FileWriter fw = null;
		BufferedWriter bw = null;
	
		try {
			fw = new FileWriter(f);
			bw = new BufferedWriter(fw);
	
			for (Personas n : lstPersonas) {
	
				if (n.getDni() != dni) {
					bw.write(n.getNombre() + "|" + n.getApellido() + "|" + n.getDni() + "|" + n.getAyiosExp() + "|"
							+ n.getEdad() + "|" + n.getNivel() + "|" + n.getInstrumento() + "\n");
				}
	
			}
			
//			lstPersonas.remove(selectIndex);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (bw != null) {
				try {
					bw.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (fw != null) {
				try {
					fw.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}
	@Override
	public void eliminar(String dni) {
		FileWriter fw = null;
		BufferedWriter bw = null;

		try {
			fw = new FileWriter(f);
			bw = new BufferedWriter(fw);

			for (Personas n : lstPersonas) {

				if (n.getDni() != dni) {
					bw.write(n.getNombre() + "|" + n.getApellido() + "|" + n.getDni() + "|" + n.getAyiosExp() + "|"
							+ n.getEdad() + "|" + n.getNivel() + "|" + n.getInstrumento() + "\n");
				}

			}
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (bw != null) {
				try {
					bw.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (fw != null) {
				try {
					fw.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}

	/**
     * Carga los datos del sistema de persistencia elegido
     * @return
     */
	public void guardaSesion() {

		ObjectInputStream lectura_datos = null;
		try {
			lectura_datos = new ObjectInputStream(new FileInputStream(path));
			lstPersonas = (ArrayList<Personas>)lectura_datos.readObject();
		} catch (FileNotFoundException fnfe ) {
		  fnfe.printStackTrace();
		} catch (ClassNotFoundException cnfe ) { 
		  cnfe.printStackTrace();
		} catch (IOException ioe) { 
		  ioe.printStackTrace();
		} finally {
		  if (lectura_datos != null)
		  try {
			  lectura_datos.close();
		  } catch (IOException ioe) { 
		    ioe.printStackTrace();
		  }
		}
	}
	
	//metodos
	@Override
	public void cargar() {

		FileWriter fw = null;
		BufferedWriter bw = null;
		
		
		try {
			if (!f.exists()) {
				f.createNewFile();
			}
			if (f.exists()) {
				fw = new FileWriter(f, true);
				bw = new BufferedWriter(fw);

				for (Personas n : lstPersonas) {
					bw.write(n.getNombre() + "|" + n.getApellido() + "|" + n.getDni() + "|" + n.getAyiosExp() + "|"
							+ n.getEdad() + "|" + n.getNivel() + "|" + n.getInstrumento() + "\n");
				}
			}

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			if (bw != null) {
				try {
					bw.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (fw != null) {
				try {
					fw.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}

		}
	}

	
}
