package threadsJarroba;
/**
 * Fecha: 5 de septiembre
 * Autor: Valeria Catalina Caycedo Ramirez
 * Tema: Talller Hilos en Java
 *  - Evaluación de desempeño entre hilos y sin hilos
 */
//implementa thread en lugar de runnable
public class CajeraThread extends Thread {
//Tiene como atributos el nombre de la cajera, el cliente que va a atender y el tiempo inicial de referencia
	private String nombre;

	private Cliente cliente;

	private long initialTime;

	//constructores, getters y setters
	public CajeraThread() {
	}

	public CajeraThread(String nombre, Cliente cliente, long initialTime) {
		this.nombre = nombre;
		this.cliente = cliente;
		this.initialTime = initialTime;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public long getInitialTime() {
		return initialTime;
	}

	public void setInitialTime(long initialTime) {
		this.initialTime = initialTime;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	//inicia con el start() de la clase Thread
	@Override
	public void run() {
	//se procesan las	compras del cliente
		System.out.println("La cajera " + this.nombre + " COMIENZA A PROCESAR LA COMPRA DEL CLIENTE " 
					+ this.cliente.getNombre() + " EN EL TIEMPO: " 
					+ (System.currentTimeMillis() - this.initialTime) / 1000 
					+ "seg");

		// Se procesa el pedido en X segundos
		for (int i = 0; i < this.cliente.getCarroCompra().length; i++) {
			//simula el tiempo que tarda en procesar cada producto
			this.esperarXsegundos(cliente.getCarroCompra()[i]);
			System.out.println("Procesado el producto " + (i + 1) 
						+ " del cliente " + this.cliente.getNombre() + "->Tiempo: " 
						+ (System.currentTimeMillis() - this.initialTime) / 1000 
						+ "seg");
		}
		//lo que imprime al finalizar
		System.out.println("La cajera " + this.nombre + " HA TERMINADO DE PROCESAR " 
						+ this.cliente.getNombre() + " EN EL TIEMPO: " 
						+ (System.currentTimeMillis() - this.initialTime) / 1000 
						+ "seg");
	}

	private void esperarXsegundos(int segundos) {
		try {
			Thread.sleep(segundos * 1000);
		} catch (InterruptedException ex) {
			Thread.currentThread().interrupt();
		}
	}

}