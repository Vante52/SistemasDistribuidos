package threadsJarroba;

/**
 * Fecha: 5 de septiembre
 * Autor: Valeria Catalina Caycedo Ramirez
 * Tema: Talller Hilos en Java
 *  - Evaluación de desempeño entre hilos y sin hilos
 */
public class MainRunnable implements Runnable{
	
	private Cliente cliente;
	private Cajera cajera;
	private long initialTime;
	
	public MainRunnable (Cliente cliente, Cajera cajera, long initialTime){
		this.cajera = cajera;
		this.cliente = cliente;
		this.initialTime = initialTime;
	}

	public static void main(String[] args) {

		Cliente cliente1 = new Cliente("Cliente 1", new int[] { 2, 2, 1, 5, 2, 3 });
		Cliente cliente2 = new Cliente("Cliente 2", new int[] { 1, 3, 5, 1, 1});
		
		Cajera cajera1 = new Cajera("Cajera 1");
		Cajera cajera2 = new Cajera("Cajera 2");
		
		// Tiempo inicial de referencia
		long initialTime = System.currentTimeMillis();
		System.out.println("MainRunnable: Tiempo inicial de referencia: " + initialTime + "seg");
		//usa Runnable para crear los procesos que se ejecutarán en hilos separados
		Runnable proceso1 = new MainRunnable(cliente1, cajera1, initialTime);
		Runnable proceso2 = new MainRunnable(cliente2, cajera2, initialTime);
		//inicia los hilos
		new Thread(proceso1).start();
		new Thread(proceso2).start();

	}
	//implementa el metodo run() de la interfaz Runnable
	//dentro del metodo run(), llama al metodo procesarCompra() de la clase Cajera
	@Override
	public void run() {
		this.cajera.procesarCompra(this.cliente, this.initialTime);
	}

}
