package nominaBecarios;

public class Nomina {

	//atributos
	private String mes;

	private double nominaMensualTotal;
	
	//constructor
	public Nomina(String mes,double nominaMensualTotal) {
		this.mes = mes;
		this.nominaMensualTotal = nominaMensualTotal;
	}
	//getters and setters
	public String getMes() {
		return mes;
	}
	
	public double getNominaMensualTotal() {
		return nominaMensualTotal;
	}
	public void setMes(String mes) {
		this.mes = mes;
	}
	
	public void setNominaMensualTotal(double nominaMensualTotal) {
		this.nominaMensualTotal = nominaMensualTotal;
	}
	@Override
	public String toString() {
		return "MES:  " + mes + "\sNOMINA TOTAL MENSUAL:  " + nominaMensualTotal;
	}
	
	
	
	

}
