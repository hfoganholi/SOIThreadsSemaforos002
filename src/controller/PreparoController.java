package controller;

import java.util.concurrent.Semaphore;

public class PreparoController extends Thread {
	
	private int idPrato;
	private Semaphore semaforo;
	
	public PreparoController(int idPrato, Semaphore semaforo) {
        this.idPrato = idPrato;
        this.semaforo = semaforo;
    }

    @Override
    public void run() {
        String nomePrato;
        double tempoTotal;

        if (idPrato % 2 == 0) {
            nomePrato = "Lasanha à Bolonhesa";
            tempoTotal = (Math.random() * 0.6 + 0.6); // 0.6 a 1.2
        } else {
            nomePrato = "Sopa de Cebola";
            tempoTotal = (Math.random() * 0.3 + 0.5); // 0.5 a 0.8
        }

        // Cozimento com progresso
        System.out.println("Prato " + idPrato + " (" + nomePrato + ") iniciado.");
        int ciclos = (int)(tempoTotal / 0.1);
        for (int i = 1; i <= ciclos; i++) {
            try {
                sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            int percentual = (i * 100) / ciclos;
            System.out.println("Prato " + idPrato + ": " + percentual + "% pronto.");
        }

        // Entrega 
        // Início da Seção Crítica
        try {
            semaforo.acquire();
            System.out.println("Prato " + idPrato + " pronto! Entregando...");
            sleep(500); // 0.5s entrega
            System.out.println("Prato " + idPrato + " entregue!");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            semaforo.release();
            // Fim da Seção Crítica
        }
    }
}
