package nominaBecarios;

public class Empleado extends Persona {
	//atributos propios
	private static int contadorId= 10000;
	private int diasTrabajados;
	private int horasExtra;
	private Puesto puesto;
	//constructor sin paràmetros
	
	public Empleado(){}
	
	//constructor con paràmetros
	public Empleado(String nombre, String apellido, int edad, String domicilio, Puesto puesto,  int diasTrabajados,  int horasExtra) {
		super(contadorId++, nombre, apellido, edad, domicilio);
		this.diasTrabajados = diasTrabajados;
		this.horasExtra = horasExtra;
		this.puesto = puesto;
	}
	
	//getters and setters
	public int getDiasTrabajados() {
		return diasTrabajados;
	}

	public int getHorasExtra() {
		return horasExtra;
	}

	public Puesto getPuesto() {
		return puesto;
	}

	public void setDiasTrabajados(int diasTrabajados) {
		this.diasTrabajados = diasTrabajados;
	}

	public void setHorasExtra(int horasExtra) {
		this.horasExtra = horasExtra;
	}

	public void setPuesto(Puesto puesto) {
		this.puesto = puesto;
	}

	@Override
	public String toString() {
		return "\nId Empleado: "+super.getId()+"\nNOMBRE: "+ super.getNombre() +"\nAPELLIDO: " + super.getApellido() + "\nEDAD: " + super.getEdad()
		+ "\nDOMICILIO: " +  super.getDomicilio()+ 	"\nDIAS TRABAJADOS: " + diasTrabajados + "\nHORAS EXTRA: " + horasExtra + "\nPUESTO: " + puesto;
	}	
	
	
	
}
