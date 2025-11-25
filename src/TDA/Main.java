/**
 * 
 */
package TDA;
import java.util.*;
/**
 * @author Admin
 *
 */
public class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		alumno a1 =  new alumno("Juan" , "Perez", 123);
		alumno a2 = new alumno("Franco","Gomez", 456);
		alumno a3 = new alumno("Maria", "Hernandez", 789);
		alumno a4 = new alumno("Julio","Cortazar", 1011);
		alumno a5 = new alumno ("Sandra", "Marquez", 1213);
		alumno a6 =  new alumno("Ulises" , "Velez", 1415);
		alumno a7 = new alumno("Elena","Garro", 1617);
		alumno a8 = new alumno("Alejandra", "Pizarnik", 1819);
		alumno a9 = new alumno("Abril","Viña", 2021);
		alumno a10 = new alumno ("Sergio", "Calderon", 2223);
		
		ListaTDA ListaTDA = new ListaTDA();
		ListaTDA.inicializarLista();
		ListaTDA.agregarAlumno(a1);
		ListaTDA.agregarAlumno(a2);
		ListaTDA.agregarAlumno(a3);
		ListaTDA.agregarAlumno(a4);
		ListaTDA.agregarAlumno(a5);
		ListaTDA.agregarAlumno(a6);
		ListaTDA.agregarAlumno(a7);
		ListaTDA.agregarAlumno(a8);
		ListaTDA.agregarAlumno(a9);
		ListaTDA.agregarAlumno(a10);
		
		//Menu
		
		while (true) {
			System.out.println("---Menu principal---");
			System.out.println("1- Agregar alumno");
			System.out.println("2- Eliminar alumno");
			System.out.println("3- Ver lista de alumnos (alfabeticamente)");
			System.out.println("  ");
			Scanner op = new Scanner(System.in);
			System.out.print("Elija una opcion (o 0 para salir): ");
			int num= op.nextInt();
			if (num == 1) {
				System.out.print("Ingrese el nombre:");
				String nombre = op.next();
				System.out.print("Ingrese el apellido:");
				String apellido = op.next();
				System.out.print("Ingrese el Dni o Pasaporte:");
				int dni = op.nextInt();
				boolean compro=ListaTDA.comprobar(dni);
				if (compro==false) {
					ListaTDA.agregarAlumno(new alumno(nombre, apellido, dni));
				}else {System.out.println("-------------------No Puede Registrar el Usuario-------------------");}
				
				
			} else if (num == 2) {
				System.out.print("Ingrese el legajo del alumno:");
				int leg= op.nextInt();
				ListaTDA.eliminarAlumno(leg);
				
			} else if (num == 3) {
				ListaTDA.ordenarLista();
				ListaTDA.reiniciarLista();
				System.out.print(ListaTDA.getPuntero().getNombre() + " " + ListaTDA.getPuntero().getApellido() + ": ");
				System.out.println(ListaTDA.getPuntero().getLegajo());
				while (ListaTDA.haySiguiente()) {
					ListaTDA.siguiente();
					System.out.print(ListaTDA.getPuntero().getNombre() + " " + ListaTDA.getPuntero().getApellido() + ": ");
					System.out.println(ListaTDA.getPuntero().getLegajo());
					}
			} else {
				break;
			}
		}
		
		
	}
}
