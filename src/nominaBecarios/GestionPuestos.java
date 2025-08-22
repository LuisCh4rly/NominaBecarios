package nominaBecarios;
import java.util.Scanner;
import java.util.Map;


public class GestionPuestos implements Gestion {
	private Scanner lector;
	private Map<Integer,Puesto> puestos;
	
	//constructor con párametros
	public GestionPuestos(Map<Integer,Puesto>puestos,Scanner lector) {
		this.puestos = puestos;
		this.lector = lector;
	}
	
	private String validacionPuesto() {
		String nombrePuesto=null;
		boolean valido = false;
		while (!valido) {
			nombrePuesto = Gestion.leerTexto("Ingrese el nombre del puesto: ");
			if (!nombrePuesto.replaceAll("\\s+", "").equalsIgnoreCase("directivo")) {
				valido= true;
			}else{ 
				System.out.println("No puede registrar un puesto Directivo");
			}	
		}	
		return nombrePuesto;
	}
	public void alta() {	
		
		System.out.println("REGISTRO DE PUESTO");
		String nombrePuesto = validacionPuesto();
		double salarioDiario = Gestion.leerDecimal("Ingrese el salario diario del puesto: ");
		double salarioHoraExtra = Gestion.leerDecimal("Ingrese pago por hora extra: ");
		
		//creacion de nuevo objeto DIRECTIVO
		Puesto nuevo = new Puesto(nombrePuesto,salarioDiario,salarioHoraExtra);
		
		//guardar el objeto empleado en el mapa, como clave idEmpelado
		puestos.put(nuevo.getIdPuesto(), nuevo);
		System.out.println("Puesto registrado exitosamente");
		System.out.println(nuevo.toString());
						
	}
	public void baja() {
	}
	public void actualizar() {
	}
	public void consultar() {
	puestos.forEach((key,value)->System.out.println(value));
	}

}