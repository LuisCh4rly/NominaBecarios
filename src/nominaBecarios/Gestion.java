package nominaBecarios;
import java.util.Scanner;
public interface Gestion {
	
	public static Scanner lector = new Scanner(System.in);
	
	public void alta();
	public void baja();
	public void actualizar();
	public void consultar();
	
	
	public static String leerTexto(String mensaje) {
		System.out.print(mensaje);
		return lector.nextLine().toUpperCase();
	}
	//metodo leer enteros mayores a 0
	public static int leerEntero(String mensaje) {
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
	//metodo leer decimales
	public static double leerDecimal(String mensaje) {
		double valor = 0.0;
		boolean valido = false;

		while (!valido) {
			try {
				System.out.print(mensaje);
                valor = Double.parseDouble(lector.nextLine()); //convertir la cadena en double
                if( 0< valor) {
					valido=true;
					
				}else {
					System.out.println("Error.Ingrese un salario válido.");
				}
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Debes ingresar un número decimal (usa punto, no coma).");
            }
        }
        return valor;
    }
	public static int validaciónEdad(String mensaje) {
		int edad = 0;
		boolean valido = false;

		while (!valido) {
			try {
				System.out.print(mensaje);
				edad = Integer.parseInt(lector.nextLine()); //convertir la cadena en entero
				if( 17< edad && edad<80) {
					valido=true;
					
				}else {
					System.out.println("Error.Ingrese una edad válida.");
				}
				
			} catch (NumberFormatException e) {
				System.out.println("Entrada inválida. Debes ingresar un número entero.");
			}
		}
		return edad;
	}

}