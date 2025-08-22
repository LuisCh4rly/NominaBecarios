package nominaBecarios;

public class Directivo extends Persona {
	private static int contadorId=20000;
	private double Salario;
	private String puesto;
	
	//constructor sin parametros
	public Directivo() {}
	
	
	//constructor con parametros
	public Directivo(String nombre, String apellido, int edad, String domicilio, double salario) {
		super(contadorId++, nombre, apellido, edad, domicilio);
		Salario = salario;
		puesto = "DIRECTIVO";
	}

	//getters and setters
	public double getSalario() {return Salario;}
	public void setSalario(double salario) { Salario = salario; }
	public String getPuesto() {
		return puesto;
	}
	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}


	@Override
	public String toString() {
		return "\nId EMPLEADO: "+super.getId()+"\nNOMBRE: "+ super.getNombre() +"\nAPELLIDO: " + super.getApellido() + "\nEDAD: " + super.getEdad()
		+ "\nDOMICILIO: " +  super.getDomicilio()+ "\nPUESTO" + puesto+ "\nSALARIO: " + Salario;
	}
	
	
	
	
	
}
