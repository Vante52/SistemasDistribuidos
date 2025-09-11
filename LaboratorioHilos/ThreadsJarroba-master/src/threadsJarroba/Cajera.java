package threadsJarroba;

/**
 * Fecha: 5 de septiembre
 * Autor: Valeria Catalina Caycedo Ramirez
 * Tema: Talller Hilos en Java
 *  - Evaluación de desempeño entre hilos y sin hilos
 */
//no extiende de Thread ni implementa Runnable
public class Cajera {
//solo tiene nombre como único atributo
	private String nombre;

	public Cajera() {
	}
	//constructor que inicializa el nombre
	public Cajera(String nombre) {
		this.nombre = nombre;
	}
	// setters y getters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	//metodo procesarCompra que recibe un objeto Cliente y un long timeStamp
	//aquí hay una gran diferencia con respecto a la otra cajera, dado que esta recibe por parametro el cliente y el tiempo inicial
	//y no los tiene como atributos de la clase
	public void procesarCompra(Cliente cliente, long timeStamp) {

		System.out.println("La cajera " + this.nombre + 
				" COMIENZA A PROCESAR LA COMPRA DEL CLIENTE " + cliente.getNombre() + 
				" EN EL TIEMPO: " + (System.currentTimeMillis() - timeStamp) / 1000	+
				"seg");

		for (int i = 0; i < cliente.getCarroCompra().length; i++) {
			this.esperarXsegundos(cliente.getCarroCompra()[i]);
			System.out.println("Procesado el producto " + (i + 1) + 
					" ->Tiempo: " + (System.currentTimeMillis() - timeStamp) / 1000 + 
					"seg");
		}

		System.out.println("La cajera " + this.nombre + " HA TERMINADO DE PROCESAR " + 
							cliente.getNombre() + " EN EL TIEMPO: " + 
							(System.currentTimeMillis() - timeStamp) / 1000 + "seg");

	}
	//en caso de que el hilo se interrumpa, se captura la excepción y se reinterrumpe el hilo
	// este metodo solo es para el tiempo
	private void esperarXsegundos(int segundos) {
		try {
			Thread.sleep(segundos * 1000);
		} catch (InterruptedException ex) {
			Thread.currentThread().interrupt();
		}
	}

}