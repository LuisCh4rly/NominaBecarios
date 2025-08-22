package nominaBecarios;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Scanner;
import java.util.Optional;

public class GestionNomina {

	//atributos
	private ArrayList<Nomina>historialNomina; 
	private Map<Integer,Empleado>empleados;
	private Map<Integer,Directivo>directivos;
	private Scanner lector;
	
	
	//constructor
	public GestionNomina(Scanner lector, Map<Integer,Empleado>empleados, Map<Integer,Directivo>directivos,ArrayList<Nomina>historialNomina) {
		this.lector = lector;
		this.empleados = empleados;
		this.directivos = directivos;
		this.historialNomina = historialNomina;
		
		
	}
	

	private String leerTexto(String mensaje) {
		System.out.print(mensaje);
		return lector.nextLine().toUpperCase();
	}
	private int leerEntero(String mensaje) {
		int valor = 0;
		boolean valido = false;

		while (!valido) {
			try {
				System.out.print(mensaje);
				valor = Integer.parseInt(lector.nextLine()); //convertir la cadena en entero
				if( 0<valor) {
					valido=true;
					
				}else {
					System.out.println("Error.No se aceptan numeros negativos.");
				}
				
			} catch (NumberFormatException e) {
				System.out.println("Entrada inválida. Debes ingresar un número entero.");
			}
		}
		return valor;
	}
	public void menuNomina() {
		int opcion;

        do {
            System.out.println("\n------- MENÚ NOMNINA -------");
            System.out.println("1. Nomina Empleado");
            System.out.println("2. Nomina Total");
            System.out.println("3. Visualizar Historial");
            System.out.println("4. Salir");
            opcion = leerEntero("Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                		nominaIndividual();
                		break;
                case 2:
                		nominaCompleta();
                		break;
                case 3:
                		visualizarNomina();
                		break;
                case 4:
                		break;
                    
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 4);
	}
	
	private void nominaIndividual() {
		//buscar id del empleado o directivo
		int id = leerEntero("Ingrese el id del personal");
		if (empleados.containsKey(id)) {
			Empleado empleado = empleados.get(id);
			Puesto puestoEmpleado = empleado.getPuesto();
			double salario = empleado.getDiasTrabajados()*puestoEmpleado.getSalarioDia(); 
			double horasExtra = empleado.getHorasExtra()*puestoEmpleado.getPagoHoraExtra();
			double salarioMensual=salario +horasExtra;
			System.out.println("ID EMPLEADO: "+ empleado.getId() + "\nPUESTO: " + 
			empleado.getPuesto() +"\nSALARIO: "+salario +"\nPAGO HORAS EXTRA: "+horasExtra+ "\nSALARIO MENSUAL: "+ salarioMensual );
		}else if(directivos.containsKey(id)){	
			Directivo directivo = directivos.get(id);
			System.out.println("ID DIRECTIVO" + directivo.getId() +"PUESTO: "+directivo.getPuesto() +"Salario Mensual "+ directivo.getSalario() );
		}else {
			 System.out.println("No se encuentra personal con ese id");
		}
	}
	private void nominaCompleta() {
		double[] salarioe={0};
		double[] horasExtra= {0};
		double[] salariod= {0}; //variable mutable para lambdas //asegurar que la referencia no se pierda
		double salarioTotal, nominaTotal;
		empleados.forEach((k,v)-> salarioe[0]+=v.getDiasTrabajados()*v.getPuesto().getSalarioDia());
		empleados.forEach((k,v)-> horasExtra[0]+=v.getHorasExtra()*v.getPuesto().getPagoHoraExtra());
		directivos.forEach((k,v)-> salariod[0]+=v.getSalario());
		
		salarioTotal= salarioe[0]+salariod[0];
		nominaTotal= salarioTotal+horasExtra[0];
		System.out.println("Salarios Mensual Total: "+ salarioTotal);
		System.out.println("Pago de horas extra Mensual Total: "+ horasExtra[0]);
		System.out.println("Nomina Total: "+ nominaTotal);
		GuardarNomina(nominaTotal);
		
	}
	private void GuardarNomina(double nominaTotal) {
		int opcion;
        System.out.println("¿Desea guardar la nomina?");
            System.out.println("1. Sí");
            System.out.println("2. No");
            opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1:
                		String mes = leerTexto("Ingrese el mes al que corresponde: ");
                		//buscar en la lista el primer elemento que coincida con el mes puesto por el usuario
                		Optional<Nomina> resultado = historialNomina.stream()
                				.filter(h -> h.getMes().equalsIgnoreCase(mes.replaceAll("\\s+", "")))
                			    .findFirst();
                		if (resultado.isPresent()) {
                			//retornar el elemento nomina para trabajar en el
                			Nomina registro = resultado.get();
                			//preguntar si se desea rescribir la informacion en caso de que ya exista
                		    if (registro.getNominaMensualTotal() > 0) {
                		        System.out.println("Ya existe un monto para " + registro.getMes() + ": $" + registro.getNominaMensualTotal());
                		        opcion = leerEntero("¿Deseas sobrescribirlo? 1. Sí, 2. No\s");
                		        if (opcion == 1) {
                		            registro.setNominaMensualTotal(nominaTotal);
                		            System.out.println("Nómina actualizada.");
                		        } else {
                		            System.out.println("Nómina no modificada.");
                		        }
                		    } else {
                		        registro.setNominaMensualTotal(nominaTotal);
                		        System.out.println("Nómina guardada.");
                		    }
                		} else {
                		    System.out.println("Mes inválido.");
                		}
                		
                case 2:
                		break;
                default:
                		System.out.println("Opción inválida.");
            }
         		
	}
	private void visualizarNomina() {
        System.out.println("\n¿Cómo deseas ver el historial?");
        System.out.println("1. Alfabéticamente por mes");
        System.out.println("2. De menor a mayor por total");
        System.out.println("3. De mayor a menor por total");

        int opcionOrden = leerEntero("");

        switch (opcionOrden) {
            case 1:
                historialNomina.sort(Comparator.comparing(n-> n.getMes()));
                break;
            case 2:
                historialNomina.sort(Comparator.comparingDouble(n->n.getNominaMensualTotal()));
                break;
            case 3:
            	historialNomina.sort(Comparator.comparingDouble(n->n.getNominaMensualTotal()));
            	Collections.reverse(historialNomina);
                break;
            default:
                System.out.println("Opción inválida.");
        }

        System.out.println("\n Historial de Nómina:");
        for (Nomina h : historialNomina) {
           System.out.println(h.toString());
        }	
	}
}
