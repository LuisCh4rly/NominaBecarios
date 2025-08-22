package nominaBecarios;
import java.util.Scanner;
import java.util.Map;


public class GestionEmpleados implements Gestion {
	private Scanner lector;
	private Map<Integer,Empleado>empleados;
	private Map<Integer,Puesto>puestos;
	
	//constructor con párametros
	public GestionEmpleados(Map<Integer,Puesto>puestos,Map<Integer,Empleado>empleados,Scanner lector) {
		this.empleados = empleados;
		this.puestos = puestos;
		this.lector = lector;
	}
	private int validacionHoras() {
		boolean valido=false;
		int horas=0;
		while (!valido) {
			horas = Gestion.leerEntero("Ingrese las horas extra trabajadas: ");
			if(horas>0 && horas<=40) {
				valido=true;
			} else {
				System.out.println("Las horas trabajadas deben ser entre  0 y 40.");
			}
		}
		return horas;
	}
	public void RegistroHoras() {
		//preguntar si el empleado existe
		int opcion;
        System.out.println("-------------------Registro de Horas------------------------");
        System.out.println("1. Registro de un empleado");
        System.out.println("2. Registro para todos los empleados");
        opcion = Gestion.leerEntero("Seleccione una opción: ");
        switch(opcion) {
        	case 1:
        		int idEmpleado = Gestion.leerEntero("Ingrese el ID del empleado");
        		Empleado empleado = empleados.get(idEmpleado);
        		if (empleado!=null) {
        			int horas = validacionHoras();
        			System.out.println("Horas registradas con éxito.");
					empleado.setHorasExtra(horas);
					System.out.println(empleado.toString());
        		}else {
        			System.out.println("Empleado no encontrado");
        		}
        		break;
        	case 2:
        		int horas2= validacionHoras();
        		empleados.forEach(((k,v)->v.setHorasExtra(horas2)));
        		System.out.println("Horas registradas con éxito.");
        		break;
        	default:
        		System.out.println("Opción inválida.");
            	break;
        }
	}
	private int validacionDias() {
		boolean valido=false;
		int dias=0;
		while (!valido) {
			dias = Gestion.leerEntero("Ingrese los dias laborados: ");
			if(dias>0 && dias<=20) {
				valido=true;
			} else {
				System.out.println("Error. Los dias trabajados deben ser entre  0 y 20.");
			}
		}
		return dias;
	}
	public void RegistroDias() {
		int dias;
		
		int opcion;
        System.out.println("-------------------Registro de Días------------------------");
        System.out.println("1. Registro de un empleado");
        System.out.println("2. Registro para todos los empleados");
            opcion = Gestion.leerEntero("Seleccione una opción: ");
        switch(opcion) {
        	case 1:  
        		//preguntar si el empleado existe
        		int idEmpleado = Gestion.leerEntero("Ingrese el ID del empleado");
        		Empleado empleado = empleados.get(idEmpleado);
        		if (empleado!=null) {
        			System.out.println("Días registrados con éxito.");
        			dias = validacionDias();
        			empleado.setDiasTrabajados(dias);
        			System.out.println(empleado.toString());
        			}else {
        				System.out.println("Empleado no encontrado");
        			}
        		break;
        	case 2:
        		int dias2= validacionDias();
        		empleados.forEach(((k,v)->v.setDiasTrabajados(dias2)));
        		System.out.println("Días registrados con éxito.");
        		break;
        	default: 																		
        	System.out.println("Opción inválida.");
        	break;
        	
        }
    }

	private Puesto validacionPuesto() {
		int idPuesto = 0;
		Puesto puestoElegido = null;
		boolean valido = false;
		while (!valido) {
			idPuesto= Gestion.leerEntero("Ingrese el Id del puesto elegido: ");
			if (puestos.containsKey(idPuesto)) {
				puestoElegido = puestos.get(idPuesto);
				valido= true;
			}else{ 
				System.out.println("Puesto no encontrado. Ingrese un Id valido");
			}	
		}	
		return puestoElegido;
	}
	public void alta() {	
		String nombre = Gestion.leerTexto("Ingrese su nombre: ");
		String apellido = Gestion.leerTexto("Ingrese su apellido: ");
		int edad = Gestion.validaciónEdad("Ingrese su edad: ");
		String domicilio = Gestion.leerTexto("Ingrese su domicilio: ");
		System.out.println("Puestos disponibles\n");
		//imprimir puestos
		puestos.forEach((key,value)->System.out.println(value));
		Puesto puestoElegido = validacionPuesto();
		int horasExtras = validacionHoras();
		int diasTrabajados = validacionDias();
		
		//creacion de nuevo objeto empleado
		
		Empleado nuevo = new Empleado(nombre,apellido,edad,domicilio, puestoElegido,diasTrabajados,horasExtras);
		
		//guardar el objeto empleado en el mapa, como clave idEmpelado
		empleados.put(nuevo.getId(), nuevo);
		System.out.println("\n*******Empleado registrado exitosamente*******");
		System.out.println(nuevo.toString());
						
	}
	public void baja() {
		//pedir el id del empleado
		int idEmpleado = Gestion.leerEntero("ID del Empleado: ");
		
		//metodo remove devuelve el valor de la clave eliminada
		Empleado eliminado = empleados.remove(idEmpleado);
		if (eliminado!= null) {	
			System.out.println("Empleado eliminado correctamente");
		}else {
			System.out.println("Empleado no existente");
		}
	}
	public void actualizar() {
		//ingresar id empleado
		int idEmpleado = Gestion.leerEntero("Ingrese el ID del empleado");
		
		Empleado empleado = empleados.get(idEmpleado);
		
		//get retorna null si no existe un cliente con esa id
		if (empleado!= null) {
			String nuevoNombre = Gestion.leerTexto("Ingrese el nuevo nombre: ");
			String nuevoApellido = Gestion.leerTexto("Ingrese el neuvo apellido: ");
			int nuevaEdad = Gestion.validaciónEdad("Ingrese la nueva edad: ");
			
			empleado.setNombre(nuevoNombre);
			empleado.setApellido(nuevoApellido);
			empleado.setEdad(nuevaEdad);
	
			System.out.println("Empleado modificado con exito");
			System.out.println(empleado.toString());
		}else {
			System.out.println("Empleado NO existentente");
		}
				
	}
	public void consultar() {
		empleados.forEach((key,value)->System.out.println(value));
	}

}
