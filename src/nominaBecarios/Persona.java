package nominaBecarios;

public class Persona{
	private int id;
	private String nombre;
	private String apellido;
	private int edad;
	private String domicilio;
	//constructor sin parametros
	
	public Persona() {}
	//constructor con parametros
	public Persona(int id, String nombre, String apellido, int edad, String domicilio) {
		this.id = id;
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.domicilio = domicilio;
	}
	
	
	public int getId() { return id;}
	public String getNombre() { return nombre;}
	public String getApellido() { return apellido;}
	public int getEdad() { return edad;}
	public String getDomicilio() {return domicilio;}
	public void setId(int id) { this.id = id;}
	public void setNombre(String nombre) {this.nombre = nombre;}
	public void setApellido(String apellido) {this.apellido = apellido;}
	public void setEdad(int edad) { this.edad = edad;}
	public void setDomicilio(String domicilio) { this.domicilio = domicilio;}
	
}
