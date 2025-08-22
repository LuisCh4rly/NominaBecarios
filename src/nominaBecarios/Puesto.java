package nominaBecarios;

public class Puesto {
	private static int contadorId=30000;
	private int idPuesto;
	private String nombrePuesto;
	private double salarioDia;
	private double pagoHoraExtra;
	
	//constructor sin paràmetros
	public Puesto() {}
	
	//constructor con paràmetros
	public Puesto(String nombrePuesto, double salarioDia, double pagoHoraExtra) {
		this.idPuesto = contadorId++;
		this.nombrePuesto = nombrePuesto;
		this.salarioDia = salarioDia;
		this.pagoHoraExtra = pagoHoraExtra;
	}
	
	//getters and setters

	public int getIdPuesto() {
		return idPuesto;
	}
	public String getNombrePuesto() {
		return nombrePuesto;
	}
	public double getSalarioDia() {
		return salarioDia;
	}
	public double getPagoHoraExtra() {
		return pagoHoraExtra;
	}
	public void setIdPuesto(int idPuesto) {
		this.idPuesto = idPuesto;
	}
	public void setNombrePuesto(String nombrePuesto) {
		this.nombrePuesto = nombrePuesto;
	}
	public void setSalarioDia(double salarioDia) {
		this.salarioDia = salarioDia;
	}
	public void setPagoHoraExtra(double pagoHoraExtra) {
		this.pagoHoraExtra = pagoHoraExtra;
	}

	@Override
	public String toString() {
		return "idPuesto: " + idPuesto + "\sSalario Dia:"+ salarioDia+ "\sPago Hora Extra: "+pagoHoraExtra+"\snombrePuesto: " + nombrePuesto;
	}
	
	
	
	
}
