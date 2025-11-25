/**
 * 
 */
package TDA;

import java.util.Collections;

/**
 * @author alu802
 *
 */
public class ListaTDA {
	
	private alumno primero;
	private alumno ultimo;
	private static int cant = 0;
	private static alumno puntero = null;
	
	public void inicializarLista(){
		this.primero = null;
		this.ultimo = null;
	}
	
	public void setUltimo (alumno a) {
		this.ultimo = a;
	}
	
	public void setPrimero(alumno b) {
		this.primero = b;
	}
	
	public alumno getUltimo() {
		return ultimo;
	}
	
	public alumno getPuntero() {
		return this.puntero;
	}
	
	public void setPuntero(alumno a) {
		this.puntero = a;
	}
	
	public void agregarAlumno(alumno i) {
		if (cant == 0) {
			this.setPrimero(i);
			this.setUltimo(i);
			this.setPuntero(i);
			cant++;
		}else {
			alumno aux=this.getUltimo();
			aux.setSig(i);
			this.setUltimo(i);
			cant++;
		}
	}
	
	public void ordenarLista() {
	    boolean intercambio = true;
	    while (intercambio) {
	        intercambio = false;
	        alumno actual = this.primero;
	        alumno anterior = null;
	        while (actual != null && actual.getSig() != null) {
	            if (actual.getApellido().compareTo(actual.getSig().getApellido()) > 0) {
	                alumno siguiente = actual.getSig();
	                alumno temp = siguiente.getSig();
	                if (anterior != null) {
	                    anterior.setSig(siguiente);
	                } else {
	                    this.primero = siguiente;
	                }
	                siguiente.setSig(actual);
	                actual.setSig(temp);
	                if (temp == null) {
	                    this.ultimo = actual;
	                }
	                intercambio = true;
	            }
	            anterior = actual;
	            actual = actual.getSig();
	        }
	    }
	}
	
	
	public boolean haySiguiente() {
		if (puntero == null || puntero.getSig()==null) {
			return false;
		} else {
			return true;
		}
	}
	
	public void reiniciarLista() {
		this.setPuntero(primero);
	}
	
	public alumno siguiente() {
		this.setPuntero(this.getPuntero().getSig());
		return puntero;
	}
	
	public boolean comprobar(int DNI) {
	    boolean fake = false;
	    alumno a = this.primero;
	    
	    while (a != null && a.getDNI() != DNI) {
	        a = a.getSig();
	    }
	    
	    if (a != null && a.getDNI() == DNI) {
	        fake = true;
	    }
	    
	    return fake;
	}
	
	public alumno busqueda(int leg) {
		alumno a = this.primero;
		while (a.getDNI() != leg) {
			a = a.getSig();
		}
		return a;
	}
	
	public void eliminarAlumno(int leg) {
		if (cant == 0) {
			System.out.println("No hay elementos para eliminar.");
		} else {
			alumno b = this.busqueda(leg);
			alumno ant = this.primero;
			while (ant.getSig() != b) {
				ant = ant.getSig();
			}
			ant.setSig(b.getSig());
		}
	}
	
	
}
