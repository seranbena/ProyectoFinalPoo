package com.gemelosgravedad.controlador;

import com.gemelosgravedad.modelo.juego.EstadoJuego;
import com.gemelosgravedad.vista.PanelJuego;

import javax.swing.*;

public final class TemporizadoresJuego {

    private static final int INTERVALO_SEGUNDO_MS = 1000;
    private static final int INTERVALO_PARPADEO_MS = 140;

    private final PanelJuego panel;
    private final Timer timerSegundos;
    private final Timer timerParpadeo;
    private EstadoJuego estado;
    private volatile boolean pausado;
    private boolean parpadeo = true;

    public TemporizadoresJuego(PanelJuego panel) {
        this.panel = panel;
        timerSegundos = new Timer(INTERVALO_SEGUNDO_MS, e -> {
            EstadoJuego actual = estado;
            if (actual != null && !pausado) {
                actual.actualizarSegundo();
            }
        });
        timerParpadeo = new Timer(INTERVALO_PARPADEO_MS, e -> {
            parpadeo = !parpadeo;
            panel.setParpadeoVisible(parpadeo);
        });
    }

    public void setEstado(EstadoJuego estado) {
        this.estado = estado;
        parpadeo = true;
        panel.setParpadeoVisible(true);
    }

    public void iniciar() {
        pausado = false;
        EstadoJuego actual = estado;
        if (actual != null && !actual.getMarcador().isJuegoTerminado()) {
            timerSegundos.start();
            timerParpadeo.start();
        }
    }

    public void alternarPausa() {
        EstadoJuego actual = estado;
        if (actual == null || actual.getMarcador().isJuegoTerminado()) {
            return;
        }
        pausado = !pausado;
        if (pausado) {
            timerSegundos.stop();
            timerParpadeo.stop();
        } else {
            timerSegundos.start();
            timerParpadeo.start();
        }
    }

    public void detener() {
        pausado = false;
        timerSegundos.stop();
        timerParpadeo.stop();
    }

    public boolean isPausado() {
        return pausado;
    }
}
