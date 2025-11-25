package TDA;

public class alumno {

	private String nombre;
	private String apellido;
	private static int contador = 1000;
	private int DNI;
	private int legajo;
	private alumno sig;
	
	public alumno (String nom, String ape, int dni) {
		this.nombre = nom;
		this.apellido = ape;
		this.DNI=dni;
		this.legajo = contador++;
		this.sig = null;
	}
	
	public void setSig(alumno e) {
		this.sig = e;
	}
	public alumno getSig () {
		return sig;
	}
	
	public int getLegajo() {
		return this.legajo;
	}
	
	public String getApellido() {
		return apellido;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public int getDNI() {
		return DNI;
	}
	
	
}

