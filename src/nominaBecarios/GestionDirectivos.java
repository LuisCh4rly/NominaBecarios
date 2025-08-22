package nominaBecarios;
import java.util.Scanner;
import java.util.Map;


public class GestionDirectivos implements Gestion {
	private Scanner lector;
	private Map<Integer,Directivo> directivos;
	
	//constructor con párametros
	public GestionDirectivos(Map<Integer,Directivo>directivos,Scanner lector) {
		this.directivos = directivos;
		this.lector = lector;
	}
	
	
	public void alta() {	
		
		System.out.println("REGISTRO DE DIRECTIVO");
		String nombre = Gestion.leerTexto("Ingrese su nombre: ");
		String apellido = Gestion.leerTexto("Ingrese su apellido: ");
		int edad = Gestion.validaciónEdad("Ingrese su edad: ");
		String domicilio = Gestion.leerTexto("Ingrese su domicilio: ");
		double salario = Gestion.leerDecimal("Ingrese su salario mensual: ");
		//creacion de nuevo objeto DIRECTIVO
		Directivo nuevo = new Directivo(nombre,apellido,edad,domicilio,salario);
		
		//guardar el objeto empleado en el mapa, como clave idEmpelado
		directivos.put(nuevo.getId(), nuevo);
		System.out.println("Directivo registrado exitosamente");
		System.out.println(nuevo.toString());
						
	}
	public void baja() {
	}
	public void actualizar() {
	}
	public void consultar() {
	directivos.forEach((key,value)->System.out.println(value));
	}

}