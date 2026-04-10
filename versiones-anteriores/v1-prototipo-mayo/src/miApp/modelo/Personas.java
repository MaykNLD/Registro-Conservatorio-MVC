package miApp.modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Personas {

	//Atributos
	private String nombre;
	private String apellido;
	private String dni;
	private double ayiosExp;
	private String edad;
	private String nivel;
	private String instrumento;
	
	//Fichero
	File ficheroProducto = new File(".\\datosPersonas\\Archivo.txt");
	
	//lista
	private ArrayList<Personas> listaP = new ArrayList<Personas>();
	
	Personas objeto = null;
	//constructor
	public Personas() {
		
	}
	public Personas(String nombre, String apellido, String dni, double ayiosExp, String edad, String nivel, String instrumento) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.dni = dni;
		this.ayiosExp = ayiosExp;
		this.edad = edad;
		this.nivel = nivel;
		this.instrumento = instrumento;
	}
	
	//get y set
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
//-------
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
//--------
	public String getEdad() {
		return edad;
	}
	public void setEdad(String edad) {
		this.edad = edad;
	}
//-------
	public String getNivel() {
		return nivel;
	}
	public void setNivel(String nivel) {
		this.nivel = nivel;
	}

//---------
	public String getInstrumento() {
		return instrumento;
	}
	public void setInstrumento(String instrumento) {
		this.instrumento = instrumento;
	}
//-------
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
//-----
	public double getAyiosExp() {
		return ayiosExp;
	}
	public void setAyiosExp(double ayiosExp) {
		this.ayiosExp = ayiosExp;
	}
	///
	@Override
	public String toString() {
		return getDni()+" "+getNombre()+" "+getNivel();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	//metodos
		//metodoGuardar en ArrayList
	public void insertarPersonas(String nombre, String apellido, String dni, double ayiosExp, String edad, String nivel, String instrumento) {
		setNombre(nombre);
		setApellido(apellido);
		setDni(dni);
		setAyiosExp(ayiosExp);
		setEdad(edad);
		setNivel(nivel);
		setInstrumento(instrumento);
		
		try {
			BufferedWriter bw = new BufferedWriter( new OutputStreamWriter(new FileOutputStream(ficheroProducto, true), "utf-8"));
			
			try {
				bw.write(getNombre()+"|"+getApellido()+"|"+getDni()+"|"+getAyiosExp()+"|"+getEdad()+"|"+getNivel()+"|"+getInstrumento()+"\n");
	            bw.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void DetxtAObjeto()
    {
       try
       {
        String linea = null;
        BufferedReader leerFichero = new BufferedReader (new FileReader(ficheroProducto));    
        while( (linea = leerFichero.readLine()) != null)
        {
           //este bucle es para meter todos los datos leidos de archivo de texto separlo en atributos y convertirlos a objeto para poder trabajar con el 
           //en esta parte le digo que lo separe en tokens pero ojo estos tokens son solo Strings tengo que convertirlos para poder emterlos en el objeto y trabajar con ellos
           StringTokenizer mistokens = new StringTokenizer(linea, "\t");
           //String nombre, String apellido, String dni, double ayiosExp, String edad, String nivel, String instrumento
           String nombre =  mistokens.nextToken().trim();
           String apellido =  mistokens.nextToken().trim();
           String dni =  mistokens.nextToken().trim();
           double ayiosExp =  mistokens.nextToken().trim().hashCode();
           String edad =  mistokens.nextToken().trim();
           String nivel =  mistokens.nextToken().trim();
           String instrumentos =  mistokens.nextToken().trim();
           
           
           
           
           //lo paso al constructor para que me cree los objetos
           objeto = new Personas(nombre, apellido, dni, ayiosExp, edad, nivel, instrumentos);
           //lo añado al vecto para poder jugetear con el 
           listaP.add(objeto);
           for(Personas p : listaP) {
        	   System.out.println(p.getNombre());
           }
           
           }
        leerFichero.close();
      
      }catch (Exception ex) 
      {  
         //Captura un posible error le imprime en pantalla   
         System.out.println(ex.getMessage());  
      }
  }   
	
  public void ActualizarArraList()
  {
     //Este es el ArrayList declarado arriba 
     listaP.clear();
     DetxtAObjeto(); 
  }
     public void MostrarObjetos()
     {
    if( listaP.size()==0){DetxtAObjeto();}
    System.out.println("=================== Personas==============");     
    for(Personas n:listaP)
    {
     System.out.println(n.getNombre()+"|"+n.getApellido()+"|"+n.getDni()+"|"+n.getAyiosExp()+"|"+n.getEdad()+"|"+n.getNivel()+"|"+n.getInstrumento()+"\n");
    }  
  }
  
  
  public void modificarFichero()
 {
   try{
       //lo primero es Buscar el dato si no como lo vas a modificar
       //lo segundo es mostrarlo por logica si no sabes lo que tienes como vas a modificarlo 
       //lo tercero es modificarlo para esto tienes que saber que dentro de este objeto tu quieres modificar un campo ahora hay que desplegar un switch case para saber que valor vas a modificar 
       //cuarto ya tienes el ArrayList, modficicalo,   
      if( listaP.size()==0){
    	  DetxtAObjeto();
      }
         //PASO 1 Y 2 FUNCION DE BUSQUEDA Y MOSTRADO 
       Scanner en =new Scanner(System.in).useDelimiter("\n");
            //PASO 3 CREAR UN SWIRH CASE CON LAS OPCIONES A MODIFICAR
            //creo una variable para escanear lo que entra por teclado para asi poder modificar mas facilmente
            
       int opc=10;
            
       while(opc!=7)
            {
              opc=en.nextInt();
              switch(opc)
              {
                   case 1: System.out.println("Introducir el id del producto y la nueva id");
                           
                   //n.getId()==idNumero
                   
                  // String      cadena=en.next(); 
                  String    idNumero=en.next(); 
                  String    numero=en.next();        
                   for(Personas n:listaP)
                   {
                      
                     if(n.getDni()==idNumero){
                         
                       n.dni =numero;     
                       System.out.println("=========================== Articulo=========================================================================================================================================================================================");
                       System.out.println(n.getNombre()+"|"+n.getApellido()+"|"+n.getDni()+"|"+n.getAyiosExp()+"|"+n.getEdad()+"|"+n.getNivel()+"|"+n.getInstrumento()+"\n");
                       System.out.println("============================FIN==============================================================================================================================================================================================");
                       break;
                     }else{
                         System.out.println("el producto no ha sido encontrado");
                                        }  
                   }
                   break;
                   
                   
                   
                   
                   case 2: System.out.println("Inserte la descripcion del producto y la  nueva descripcion del mismo");
                   String  cadena=en.next();        
                   String cadenaNueva=en.next();        
                   for(Personas n:listaP)
                   {
                      
                     if(n.getDni().equals(cadena)){
                         
                       n.nombre = cadenaNueva;     
                       System.out.println("=========================== Articulo=========================================================================================================================================================================================");
                       System.out.println(n.getNombre()+"|"+n.getApellido()+"|"+n.getDni()+"|"+n.getAyiosExp()+"|"+n.getEdad()+"|"+n.getNivel()+"|"+n.getInstrumento()+"\n");
                       System.out.println("============================FIN==============================================================================================================================================================================================");
                       break;
                     }else{
                         System.out.println("el producto no ha sido encontrado");
                      }  
                   }
                   
                   
                   
                   
                   
                   break;
                   case 3: System.out.println("Inserte la descripcion del producto y el precio nuevo");
                   
                          cadena=en.next();        
                   double precioNuevo=en.nextDouble();        
                   for(Personas n:listaP)
                   {
                      
                     if(n.getDni().equals(cadena)){
                         
                       n.ayiosExp=precioNuevo;     
                       System.out.println("=========================== Articulo=========================================================================================================================================================================================");
                       System.out.println(n.getNombre()+"|"+n.getApellido()+"|"+n.getDni()+"|"+n.getAyiosExp()+"|"+n.getEdad()+"|"+n.getNivel()+"|"+n.getInstrumento()+"\n");
                       System.out.println("============================FIN==============================================================================================================================================================================================");
                       break;
                     }else{
                         System.out.println("el producto no ha sido encontrado");
                     }  
                   }
                   break;
                   
                   case 4: System.out.println("Inserte la descripcion y la cantidad nueva ");
                  
                          cadena=en.next();        
                         numero=en.next();        
                   for(Personas n:listaP)
                   {
                      
                     if(n.getDni().equals(cadena)){
                         
                       n.apellido =numero;     
                       System.out.println("=========================== Articulo=========================================================================================================================================================================================");
                       System.out.println(n.getNombre()+"|"+n.getApellido()+"|"+n.getDni()+"|"+n.getAyiosExp()+"|"+n.getEdad()+"|"+n.getNivel()+"|"+n.getInstrumento()+"\n");
                       System.out.println("============================FIN==============================================================================================================================================================================================");
                       break;
                     }else{
                         System.out.println("el producto no ha sido encontrado");
                     }  
                   }
                   
                   
                   
                   
                   
                   break;
                   case 5: System.out.println("Guardar");
                   try{
                     BufferedWriter bw = new BufferedWriter(new FileWriter(ficheroProducto));
                     for(Personas n:listaP)
                     {
                         bw.write(n.getNombre()+"|"+n.getApellido()+"|"+n.getDni()+"|"+n.getAyiosExp()+"|"+n.getEdad()+"|"+n.getNivel()+"|"+n.getInstrumento()+"\n");  
                     }
                     bw.close();
                    }catch (Exception ex) 
                   {  
                     //Captura un posible error le imprime en pantalla   
                     System.out.println(ex.getMessage());  
                   }
                   
                   break;  
                   
                   
                   case 6: System.out.println("inserte el ID del producto que va borrar de la bd");
                           String v=en.next();
                           
                   try{
                     BufferedWriter bw = new BufferedWriter(new FileWriter(ficheroProducto));
                     for(Personas n:listaP)
                     {  
                         if(n.getDni()!=v){
                          bw.write(n.getNombre()+"|"+n.getApellido()+"|"+n.getDni()+"|"+n.getAyiosExp()+"|"+n.getEdad()+"|"+n.getNivel()+"|"+n.getInstrumento()+"\n");
                       }else{
                         System.out.println("el producto ha sido eliminado");
                                        }
                     }
                     bw.close();
                     listaP.clear();
                     DetxtAObjeto();
                     
                    }catch (Exception ex) 
                   {  
                     //Captura un posible error le imprime en pantalla   
                     System.out.println(ex.getMessage());  
                   }
                   
                   break;  
               }
           } 
       } catch (Exception ex) 
      {  
         //Captura un posible error le imprime en pantalla   
         System.out.println(ex.getMessage());  
      }     
    }  
 
 
}

