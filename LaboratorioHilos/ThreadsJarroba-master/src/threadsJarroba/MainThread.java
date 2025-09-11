package threadsJarroba;

/**
 * Fecha: 5 de septiembre
 * Autor: Valeria Catalina Caycedo Ramirez
 * Tema: Talller Hilos en Java
 *  - Evaluación de desempeño entre hilos y sin hilos
 */
public class MainThread {

	public static void main(String[] args) {

		Cliente cliente1 = new Cliente("Cliente 1", new int[] { 2, 2, 1, 5, 2, 3 });
		Cliente cliente2 = new Cliente("Cliente 2", new int[] { 1, 3, 5, 1, 1});

		// Tiempo inicial de referencia
		//Cada cajera es un hilo que procesa la compra de un cliente
		//Se crea una instancia de CajeraThread para cada cajera, pasando el nombre de la cajera, el cliente y el tiempo inicial
		long initialTime = System.currentTimeMillis();
		System.out.println("MainThread: Tiempo inicial de referencia: " + initialTime + "seg");
		CajeraThread cajera1 = new CajeraThread("Cajera 1", cliente1, initialTime);
		CajeraThread cajera2 = new CajeraThread("Cajera 2", cliente2, initialTime);
		//se inician los hilos con start()
		cajera1.start();
		cajera2.start();
	}
}