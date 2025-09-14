package view;

import java.util.concurrent.Semaphore;

import controller.PreparoController;

public class SimuladorCozinheiro {

	public static void main(String[] args) {
		int permissoes = 1;
		Semaphore semaforo = new Semaphore(permissoes);

		for (int idPrato = 1; idPrato <= 5; idPrato++) {
			Thread t = new PreparoController(idPrato, semaforo);
			t.start();
		}
	}
}
