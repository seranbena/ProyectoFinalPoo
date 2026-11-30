package com.gemelosgravedad.modelo.juego;

import com.gemelosgravedad.modelo.datos.TipoPowerUp;
import com.gemelosgravedad.modelo.entidades.Jugador;

public class PoderActivo {

    private TipoPowerUp tipo;
    private int segundos;

    public PoderActivo() {
        tipo = null;
        segundos = 0;
    }

    public synchronized void activar(TipoPowerUp nuevoTipo, Jugador piso, Jugador techo) {
        desactivar(piso, techo);
        tipo = nuevoTipo;
        segundos = nuevoTipo.getDuracionSegundos();
        switch (nuevoTipo) {
            case ESCUDO:
                piso.setEscudo(true);
                techo.setEscudo(true);
                break;
            case TURBO:
                piso.setTurbo(true);
                techo.setTurbo(true);
                piso.cambiarTamano(Jugador.ANCHO_TURBO, Jugador.ALTO_TURBO);
                techo.cambiarTamano(Jugador.ANCHO_TURBO, Jugador.ALTO_TURBO);
                break;
            default:
                break;
        }
    }

    public synchronized void actualizarSegundo(Jugador piso, Jugador techo) {
        if (segundos > 0) {
            segundos--;
            if (segundos == 0) {
                desactivar(piso, techo);
            }
        }
    }

    public synchronized void desactivar(Jugador piso, Jugador techo) {
        boolean teniaTurbo = piso.isTurbo() || techo.isTurbo();
        tipo = null;
        segundos = 0;
        piso.setEscudo(false);
        techo.setEscudo(false);
        piso.setTurbo(false);
        techo.setTurbo(false);
        if (teniaTurbo) {
            piso.cambiarTamano(Jugador.ANCHO_NORMAL, Jugador.ALTO_NORMAL);
            techo.cambiarTamano(Jugador.ANCHO_NORMAL, Jugador.ALTO_NORMAL);
        }
    }

    public synchronized TipoPowerUp getTipo() {
        return tipo;
    }

    public synchronized int getSegundos() {
        return segundos;
    }
}
