package entidades;

public  class Operario{

	private String id;
	private String nombre;
	private String apellido;
	private String cargo;
	private double sueldo;
	private int antiguedad;
	private double saldoNuevo;
	private double aumento;
	
	public Operario() {
	}

	public Operario(String id, String nombre, String apellido, String cargo, double sueldo, int antiguedad, double saldoNuevo, double aumento) {
		this.id = id;
		this.nombre = nombre;
		this.apellido = apellido;
		this.cargo = cargo;
		this.sueldo = sueldo;
		this.antiguedad = antiguedad;
		this.saldoNuevo = saldoNuevo;
		this.aumento = aumento;
	}
	
	public String getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public String getCargo() {
		return cargo;
	}

	public double getSueldo() {
		return sueldo;
	}

	public int getAntiguedad() {
		return antiguedad;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public void setSueldo(double sueldo) {
		this.sueldo = sueldo;
	}

	public void setAntiguedad(int antiguedad) {
		this.antiguedad = antiguedad;
	}
	
	public double getSaldoNuevo() {
		return saldoNuevo;
	}

	public double getAumento() {
		return aumento;
	}

	public void setSaldoNuevo(double saldoNuevo) {
		this.saldoNuevo = saldoNuevo;
	}

	public void setAumento(double aumento) {
		this.aumento = aumento;
	}
	
	@Override
	public String toString() {
		return "Operario [ID=" + id + ", Nombre= " + nombre + ", Apellido= " + apellido + ", Cargo= " + cargo + ", Sueldo= "
				+ sueldo + ", Antiguedad= " + antiguedad + ", Saldo Nuevo= " + saldoNuevo + ", Aumento= " + aumento + "%]";
	}
	
}