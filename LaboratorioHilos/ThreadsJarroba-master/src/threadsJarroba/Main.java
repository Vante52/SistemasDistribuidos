package threadsJarroba;

/**
 * Fecha: 5 de septiembre
 * Autor: Valeria Catalina Caycedo Ramirez
 * Tema: Talller Hilos en Java
 *  - Evaluación de desempeño entre hilos y sin hilos
 */

public class Main {

	public static void main(String[] args) {

		Cliente cliente1 = new Cliente("Cliente 1", new int[] { 2, 2, 1, 5, 2, 3 });
		Cliente cliente2 = new Cliente("Cliente 2", new int[] { 1, 3, 5, 1, 1});

		Cajera cajera1 = new Cajera("Cajera 1");
		Cajera cajera2 = new Cajera("Cajera 2");

		// Tiempo inicial de referencia
		long initialTime = System.currentTimeMillis();
		System.out.println("Main: Tiempo inicial de referencia: " + initialTime + "seg");

		//implementa los métodos de la clase Cajera para procesar las compras de los clientes
		cajera1.procesarCompra(cliente1, initialTime);
		cajera2.procesarCompra(cliente2, initialTime);
	}
}