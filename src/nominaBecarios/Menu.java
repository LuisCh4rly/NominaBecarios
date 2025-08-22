package nominaBecarios;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Menu{
	//atributos
	private Map<Integer,Empleado>empleados;
	private Map<Integer,Directivo>directivos;
	private Map<Integer,Puesto>puestos;
	ArrayList <Nomina> historial ;
	
	private Scanner lector;
	//constructor
	public Menu() {
		
		//iniciar 
		empleados = new HashMap<>();
		directivos = new HashMap<>();
		puestos = new HashMap<>();
		lector = new Scanner(System.in);//inicializando lector
		
		//precarga de información
		Puesto puesto1 = new Puesto("Programador", 3000, 800);
		Puesto puesto2 = new Puesto("Consultor", 3300, 560);
		Puesto puesto3 = new Puesto("Abogado", 5600, 900);
		puestos.put(puesto1.getIdPuesto(), puesto1);
		puestos.put(puesto2.getIdPuesto(),puesto2);
		puestos.put(puesto3.getIdPuesto(), puesto3);
		
		Empleado empleado1 = new Empleado("Luis","Cruz",23,"Volcanes 23 Tlalpan CDMX", puesto1, 20,40);
		Empleado empleado2 = new Empleado("Maribel","Ibarra",43,"Volcanes 23 Tlalpan CDMX", puesto3,15,38);
		Empleado empleado3 = new Empleado("Rafael","Cruz",54,"Volcanes 23 Tlalpan CDMX", puesto2,2,37);
		Empleado empleado4 = new Empleado("Pedro","Olvera",63,"villa 34 Milpa CDMX", puesto2, 12,40);
		Empleado empleado5 = new Empleado("Maria","Parra",33,"soles 2 Venustiano CDMX", puesto2,17,33);
		Empleado empleado6 = new Empleado("Ramiro","Correa",54,"Volcanes 23 Tlalpan CDMX", puesto3,2,32);
		empleados.put(empleado1.getId(), empleado1);
		empleados.put(empleado2.getId(), empleado2);
		empleados.put(empleado3.getId(), empleado3);
		empleados.put(empleado4.getId(), empleado4);
		empleados.put(empleado5.getId(), empleado5);
		empleados.put(empleado6.getId(), empleado6);
		
		
		Directivo directivo1 = new Directivo("Felipe","Calderon",65,"Morelos 98 Tlalpan CDMX", 34040);
		Directivo directivo2 = new Directivo("Rodrigo","Gonzales",56,"Villas  78 Tlalpan CDMX",45638.99);
		Directivo directivo3 = new Directivo("Manuel","Hernandez",45,"Flores 34 Tlalpan CDMX",34395.99);
		
		directivos.put(directivo1.getId(), directivo1);
		directivos.put(directivo2.getId(), directivo2);
		directivos.put(directivo3.getId(), directivo3);
	
		
		//inicializar arreglo del historial de nomina
		String[] meses = {"ENERO", "FEBRERO", "MARZO", "ABRIL", "MAYO", "JUNIO",
	                "JULIO", "AGOSTO", "SEPTIEMBRE", "OCTUBRE", "NOVIEMBRE", "DICIEMBRE"};
	    historial = new ArrayList<>();
	    for (String mes : meses) {
	        historial.add(new Nomina(mes, 0.0));
	    }
	    }
			
	public int leerEntero(String mensaje) {
		int valor = 0;
		boolean valido = false;

		while (!valido) {
			try {
				System.out.print(mensaje);
				valor = Integer.parseInt(lector.nextLine()); //convertir la cadena en entero
				valido = true;
			} catch (NumberFormatException e) {
				System.out.println("Entrada inválida. Debes ingresar un número entero.");
			}
		}
		return valor;
	}
	public void menu() {
		int opcion;

        do {
            System.out.println("\n------- MENÚ -------");
            System.out.println("1. Alta Empleado");
            System.out.println("2. Alta directivo");
            System.out.println("3. Baja Empleado");
            System.out.println("4. Actualizar Empleado");
            System.out.println("5. Registrar Dias trabajados");
            System.out.println("6. Registrar horas extra");
        	System.out.println("7. Consulta del personal");
        	System.out.println("8. Nuevo puesto");
        	System.out.println("9. Nomina");
            System.out.println("10. Salir");

            opcion = leerEntero("Seleccione una opción: ");
          
            GestionEmpleados gestionEmpleados= new GestionEmpleados(puestos, empleados, lector);
            GestionDirectivos gestionDirectivos= new GestionDirectivos(directivos,lector);
            GestionPuestos gestionPuestos= new GestionPuestos(puestos,lector);
            GestionNomina gestionNomina = new GestionNomina(lector,empleados,directivos,historial);
            switch (opcion) {
                case 1:
                		gestionEmpleados.alta();
                		break;
                case 2:
                		gestionDirectivos.alta();
                		break;
                case 3:
                		gestionEmpleados.baja();
                		break;
                case 4:
                		gestionEmpleados.actualizar();
                		break;
                case 5:
                		gestionEmpleados.RegistroDias();
                		break; 
                case 6:
                		gestionEmpleados.RegistroHoras();
                		break;
                	case 7:
                		System.out.println("******************PERSONAL*******************");
                		System.out.println("******************DIRECTIVOS*******************");
                		gestionDirectivos.consultar();
                		System.out.println("******************EMPLEADOS*******************");
                		gestionEmpleados.consultar();
                		break;
                case 8:
                		gestionPuestos.alta();
                		break;
                
                case 9:
                		gestionNomina.menuNomina();
                		break;
                case 10:
                    System.out.println("Vuelva pronto.");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 10);
	
	}
	}
	

