package com.gemelosgravedad.modelo.juego;

import com.gemelosgravedad.modelo.datos.Efecto;
import com.gemelosgravedad.modelo.entidades.*;

import java.util.List;

// Resuelve los choques entre los gemelos y las entidades.
public class GestorColisiones {

    private static final int PUNTOS_ENEMIGO_TURBO = 50;
    private static final int SEGUNDOS_INVULNERABILIDAD_ESCUDO = 1;

    private final Jugador jugadorPiso;
    private final Jugador jugadorTecho;
    private final List<Entidad> entidades;
    private final List<Efecto> efectos;
    private final Marcador marcador;
    private final PoderActivo poder;

    public GestorColisiones(Jugador jugadorPiso, Jugador jugadorTecho,
                            List<Entidad> entidades, List<Efecto> efectos,
                            Marcador marcador, PoderActivo poder) {
        this.jugadorPiso = jugadorPiso;
        this.jugadorTecho = jugadorTecho;
        this.entidades = entidades;
        this.efectos = efectos;
        this.marcador = marcador;
        this.poder = poder;
    }

    public void revisar() {
        for (int i = entidades.size() - 1; i >= 0; i--) {
            Entidad entidad = entidades.get(i);
            boolean golpea = (!jugadorPiso.isColgando() && entidad.colisionaCon(jugadorPiso))
                    || (!jugadorTecho.isColgando() && entidad.colisionaCon(jugadorTecho));
            if (!golpea) {
                continue;
            }
            if (entidad instanceof Cristal) {
                recogerCristal((Cristal) entidad, i);
            } else if (entidad instanceof PowerUp) {
                recogerPowerUp((PowerUp) entidad, i);
            } else if (entidad instanceof OrbeCambio) {
                recogerOrbe((OrbeCambio) entidad, i);
            } else if (entidad instanceof Enemigo) {
                chocarConEnemigo(i);
            }
        }
    }

    private void recogerCristal(Cristal cristal, int indice) {
        consumir(indice, cristal.getValor(), Efecto.CRISTAL);
    }

    private void recogerPowerUp(PowerUp powerUp, int indice) {
        poder.activar(powerUp.getTipo(), jugadorPiso, jugadorTecho);
        consumir(indice, 0, Efecto.POWER_UP);
    }

    private void recogerOrbe(OrbeCambio orbe, int indice) {
        if (!jugadorPiso.isColgando() && !jugadorTecho.isColgando()) {
            jugadorPiso.intercambiarCon(jugadorTecho);
        }
        consumir(indice, orbe.getValor(), Efecto.POWER_UP);
    }

    private void chocarConEnemigo(int indice) {
        if (jugadorPiso.isTurbo()) {
            consumir(indice, PUNTOS_ENEMIGO_TURBO, Efecto.GOLPE);
            return;
        }
        if (jugadorPiso.isEscudo()) {
            poder.desactivar(jugadorPiso, jugadorTecho);
            marcador.darInvulnerabilidad(SEGUNDOS_INVULNERABILIDAD_ESCUDO);
            consumir(indice, 0, Efecto.GOLPE);
            return;
        }
        if (marcador.isInvulnerable()) {
            return;
        }
        marcador.perderVida();
        consumir(indice, 0,
                marcador.isJuegoTerminado() ? Efecto.GAME_OVER : Efecto.GOLPE);
    }

    private void consumir(int indice, int puntos, Efecto efecto) {
        marcador.sumarPuntos(puntos);
        efectos.add(efecto);
        entidades.remove(indice);
    }
}
