package com.gemelosgravedad.modelo.juego;

import com.gemelosgravedad.modelo.datos.FormatoTiempo;

public class Marcador {

    public static final int VIDAS_INICIALES = 3;

    public static final int PUNTOS_POR_SEGUNDO = 2;

    public static final int SEGUNDOS_INVULNERABILIDAD = 2;

    public static final int SEGUNDOS_POR_NIVEL = 10;

    private int vidas = VIDAS_INICIALES;
    private int puntaje;
    private int segundos;
    private int segundosInvulnerable;
    private boolean juegoTerminado;

    public Marcador() {
    }

    public synchronized void sumarPuntos(int cantidad) {
        if (!juegoTerminado) {
            puntaje += cantidad;
        }
    }

    public synchronized void sumarSegundo() {
        if (!juegoTerminado) {
            segundos++;
            puntaje += PUNTOS_POR_SEGUNDO;
        }
    }

    public synchronized void darInvulnerabilidad(int segundos) {
        if (segundos > segundosInvulnerable) {
            segundosInvulnerable = segundos;
        }
    }

    public synchronized void perderVida() {
        if (juegoTerminado) {
            return;
        }
        vidas--;
        segundosInvulnerable = SEGUNDOS_INVULNERABILIDAD;
        if (vidas <= 0) {
            vidas = 0;
            juegoTerminado = true;
        }
    }

    public synchronized void actualizarSegundo() {
        if (segundosInvulnerable > 0) {
            segundosInvulnerable--;
        }
    }

    public synchronized boolean isInvulnerable() {
        return segundosInvulnerable > 0;
    }

    public String getTiempoTexto() {
        return FormatoTiempo.formatear(getSegundos());
    }

    public int getNivel() {
        return 1 + getSegundos() / SEGUNDOS_POR_NIVEL;
    }

    public synchronized int getVidas() {
        return vidas;
    }

    public synchronized int getPuntaje() {
        return puntaje;
    }

    public synchronized int getSegundos() {
        return segundos;
    }

    public synchronized boolean isJuegoTerminado() {
        return juegoTerminado;
    }
}
