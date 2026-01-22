package APS.UTIL;

import APS.VIEW.Tela;

public class Cronometro extends Thread {
    private volatile boolean running = false;
    private long startTime;
    private long tempoFim;
    private final Tela tela;

    public Cronometro(Tela tela) {
        this.tela = tela;
    }

    @Override
    public void run() {
        running = true;
        startTime = System.currentTimeMillis();

        while (running) {
            tempoFim = System.currentTimeMillis() - startTime;
            tela.atualizarRelogio(formatTime(tempoFim));

            try {
                Thread.sleep(10); // atualiza a cada 10 milissegundos
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        tela.atualizarRelogio(formatTime(tempoFim) + " Ms");
 
    }

    public void iniciar() {
        if (!running) {
            running = true;
            startTime = System.currentTimeMillis();
            new Thread(this).start();
        }
    }

    public void parar() {
        running = false;
        tempoFim = System.currentTimeMillis() - startTime;
    }

    public void resetar() {
        parar();
        tempoFim = 0;
        tela.atualizarRelogio("00:00.000 Ms");
    }

    private String formatTime(long millis) {
        long minutos = (millis / 60000) % 60;
        long segundos = (millis / 1000) % 60;
        long milesimos = millis % 1000;
        return String.format("%02d:%02d.%03d", minutos, segundos, milesimos);
    }
}
