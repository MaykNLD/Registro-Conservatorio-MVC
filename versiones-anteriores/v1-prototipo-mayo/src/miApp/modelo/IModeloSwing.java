package miApp.modelo;

import java.io.IOException;
import java.util.List;

public interface IModeloSwing {
	void guardaSesion();
	void cargar();
	void guardar(Personas p); //create
	//reader
	void modificar(Personas p, int selectIndex);//update
	void eliminar(Personas p);
	void eliminar(String dni);//deleted
}
