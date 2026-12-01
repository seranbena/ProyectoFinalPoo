package com.gemelosgravedad.controlador;

import com.gemelosgravedad.modelo.juego.EstadoJuego;
import com.gemelosgravedad.vista.PanelJuego;

public final class HiloJuego implements Runnable {

    private static final int FOTOGRAMAS_POR_SEGUNDO = 60;
    private static final long NANOS_POR_FOTOGRAMA = 1_000_000_000L / FOTOGRAMAS_POR_SEGUNDO;

    private final ControladorJuego controlador;
    private final PanelJuego panel;
    private final EstadoJuego estado;
    private volatile boolean ejecutando = true;

    public HiloJuego(ControladorJuego controlador, PanelJuego panel, EstadoJuego estado) {
        this.controlador = controlador;
        this.panel = panel;
        this.estado = estado;
    }

    @Override
    public void run() {
        while (ejecutando) {
            long inicio = System.nanoTime();
            if (!controlador.isPausado() && controlador.isPartidaActiva()) {
                boolean continuar = controlador.pasoJuego(estado);
                panel.repaint();
                if (!continuar) {
                    break;
                }
            }

            long espera = NANOS_POR_FOTOGRAMA - (System.nanoTime() - inicio);
            if (espera > 0) {
                try {
                    Thread.sleep(espera / 1_000_000, (int) (espera % 1_000_000));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    ejecutando = false;
                }
            }
        }
    }

    public void detener() {
        ejecutando = false;
    }
}
