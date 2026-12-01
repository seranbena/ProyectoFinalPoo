package com.gemelosgravedad.modelo.juego;

import com.gemelosgravedad.modelo.datos.Efecto;
import com.gemelosgravedad.modelo.datos.Plataforma;
import com.gemelosgravedad.modelo.entidades.Enemigo;
import com.gemelosgravedad.modelo.entidades.Entidad;
import com.gemelosgravedad.modelo.entidades.Jugador;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Estado completo de una partida y reglas principales.
public class EstadoJuego {

    public static final int ANCHO = 1000;

    public static final int ALTO = 640;

    public static final int TECHO = 64;

    public static final int PISO = 580;

    public static final int DISTANCIA_MAXIMA_SOGA = 420;

    private static final double VELOCIDAD_BASE_INICIAL = 4.0;
    private static final double INCREMENTO_VELOCIDAD_BASE = 0.6;
    private static final double INCREMENTO_VELOCIDAD_ENEMIGO = 0.35;
    private static final int PASO_NORMAL = 6;
    private static final int PASO_SOGA_TENSA = 1;
    private static final int MARGEN_CAIDA_PISO = 50;
    private static final int MARGEN_CAIDA_TECHO = 10;
    private static final int Y_COLGADO_PISO = PISO - 40;
    private static final int Y_COLGADO_TECHO = TECHO + 30;
    private static final int MARGEN_VACIO = 40;
    private static final int MARGEN_SALIDA_ENTIDAD = 20;
    private static final int X_INICIAL_JUGADORES = 150;

    private final String nombreJugador;
    private final boolean dosJugadores;
    private final Jugador jugadorAzul;
    private final Jugador jugadorAmarillo;
    private final List<Plataforma> plataformas;
    private final List<Entidad> entidades = new ArrayList<>();
    private final List<Entidad> pendientes =
            Collections.synchronizedList(new ArrayList<>());
    private final List<Efecto> efectos =
            Collections.synchronizedList(new ArrayList<>());
    private final Marcador marcador = new Marcador();
    private final PoderActivo poder = new PoderActivo();
    private final GestorColisiones colisiones;

    private volatile int tick;
    private volatile double velocidadBase = VELOCIDAD_BASE_INICIAL;

    public EstadoJuego(String nombreJugador) {
        this(nombreJugador, false);
    }

    public EstadoJuego(String nombreJugador, boolean dosJugadores) {
        this.nombreJugador = nombreJugador;
        this.dosJugadores = dosJugadores;
        this.jugadorAzul = new Jugador(X_INICIAL_JUGADORES, PISO - Jugador.ALTO_NORMAL, 1,
                new Color(64, 170, 255), "sprites/jugador_azul");
        this.jugadorAmarillo = new Jugador(X_INICIAL_JUGADORES, TECHO, -1,
                new Color(255, 210, 60), "sprites/jugador_amarillo");
        this.plataformas = List.copyOf(Nivel.crearPlataformas());
        this.colisiones = new GestorColisiones(jugadorAzul, jugadorAmarillo,
                entidades, efectos, marcador, poder);
    }

    public synchronized void actualizar() {
        if (marcador.isJuegoTerminado()) {
            return;
        }
        tick++;
        recogerPendientes();
        jugadorAzul.actualizar(plataformas);
        jugadorAmarillo.actualizar(plataformas);
        revisarCaidas();

        for (Entidad entidad : entidades) {
            entidad.actualizar();
        }
        for (int i = entidades.size() - 1; i >= 0; i--) {
            Entidad entidad = entidades.get(i);
            if (!entidad.isActiva()
                    || entidad.getX() + entidad.getAncho() < -MARGEN_SALIDA_ENTIDAD) {
                entidades.remove(i);
            }
        }
        colisiones.revisar();
    }

    private void recogerPendientes() {
        synchronized (pendientes) {
            entidades.addAll(pendientes);
            pendientes.clear();
        }
    }

    private void revisarCaidas() {
        if (enVacio(jugadorAzul) && enVacio(jugadorAmarillo)) {
            perderVidaPorCaida();
            return;
        }
        revisarCaida(jugadorAzul, jugadorAmarillo);
        revisarCaida(jugadorAmarillo, jugadorAzul);
    }

    private void revisarCaida(Jugador jugador, Jugador companero) {
        if (jugador.isColgando()) {
            return;
        }
        boolean pasoBorde = jugador.getSentidoGravedad() == 1
                ? jugador.getY() > PISO - MARGEN_CAIDA_PISO
                : jugador.getY() < TECHO - MARGEN_CAIDA_TECHO;
        if (!pasoBorde) {
            return;
        }
        if (companero.isEnSuelo() && !companero.isColgando()) {
            int yColgado = jugador.getSentidoGravedad() == 1
                    ? Y_COLGADO_PISO
                    : Y_COLGADO_TECHO;
            jugador.colgar(yColgado);
        }
    }

    private boolean enVacio(Jugador jugador) {
        if (jugador.isColgando()) {
            return true;
        }
        if (jugador.getSentidoGravedad() == 1) {
            return jugador.getY() > ALTO + MARGEN_VACIO;
        }
        return jugador.getY() + jugador.getAlto() < -MARGEN_VACIO;
    }

    private void perderVidaPorCaida() {
        marcador.perderVida();
        efectos.add(marcador.isJuegoTerminado() ? Efecto.GAME_OVER : Efecto.GOLPE);
        jugadorAzul.reaparecer();
        jugadorAmarillo.reaparecer();
    }

    public synchronized void mover(int direccion) {
        if (direccion == 0 || marcador.isJuegoTerminado()) {
            return;
        }
        int paso = pasoMovimiento();
        jugadorAzul.mover(direccion * paso, ANCHO);
        jugadorAmarillo.mover(direccion * paso, ANCHO);
    }

    public synchronized void mover(Jugador jugador, int direccion) {
        if (jugador == null || direccion == 0 || marcador.isJuegoTerminado()) {
            return;
        }
        int paso = pasoMovimiento();
        Jugador companero = jugador == jugadorAzul ? jugadorAmarillo : jugadorAzul;
        int distanciaAntes = distanciaHorizontal(jugador, companero);
        jugador.mover(direccion * paso, ANCHO);
        limitarSoga(jugador, companero, distanciaAntes, direccion);
    }

    private void limitarSoga(Jugador jugador, Jugador companero,
                             int distanciaAntes, int direccion) {
        int distanciaDespues = distanciaHorizontal(jugador, companero);
        if (distanciaDespues <= DISTANCIA_MAXIMA_SOGA
                || distanciaDespues <= distanciaAntes) {
            return;
        }
        int limite = Math.max(DISTANCIA_MAXIMA_SOGA, distanciaAntes);
        int exceso = distanciaDespues - limite;
        jugador.mover(direccion > 0 ? -exceso : exceso, ANCHO);
    }

    private int distanciaHorizontal(Jugador uno, Jugador otro) {
        int centroUno = uno.getX() + uno.getAncho() / 2;
        int centroOtro = otro.getX() + otro.getAncho() / 2;
        return Math.abs(centroUno - centroOtro);
    }

    public synchronized boolean saltar() {
        if (marcador.isJuegoTerminado()) {
            return false;
        }
        Jugador colgado = getJugadorColgadoInterno();
        if (colgado != null) {
            Jugador ancla = colgado == jugadorAzul ? jugadorAmarillo : jugadorAzul;
            if (ancla.isEnSuelo() && !ancla.isColgando() && ancla.saltar()) {
                colgado.rescatar();
                ancla.destacar();
                return true;
            }
            return false;
        }
        boolean saltoAzul = jugadorAzul.saltar();
        boolean saltoAmarillo = jugadorAmarillo.saltar();
        return saltoAzul || saltoAmarillo;
    }

    public synchronized boolean saltar(Jugador jugador) {
        if (jugador == null || marcador.isJuegoTerminado() || jugador.isColgando()) {
            return false;
        }
        Jugador colgado = getJugadorColgadoInterno();
        if (colgado != null) {
            if (jugador.isEnSuelo() && jugador.saltar()) {
                colgado.rescatar();
                jugador.destacar();
                return true;
            }
            return false;
        }
        return jugador.saltar();
    }

    public synchronized void actualizarSegundo() {
        if (marcador.isJuegoTerminado()) {
            return;
        }
        marcador.sumarSegundo();
        marcador.actualizarSegundo();
        poder.actualizarSegundo(jugadorAzul, jugadorAmarillo);
        if (marcador.getSegundos() % Marcador.SEGUNDOS_POR_NIVEL == 0) {
            subirDificultad();
        }
    }

    private void subirDificultad() {
        velocidadBase += INCREMENTO_VELOCIDAD_BASE;
        for (Entidad entidad : entidades) {
            if (entidad instanceof Enemigo) {
                Enemigo enemigo = (Enemigo) entidad;
                enemigo.acelerar(INCREMENTO_VELOCIDAD_ENEMIGO);
            }
        }
    }

    public void agregarPendiente(Entidad entidad) {
        pendientes.add(entidad);
    }

    public List<Efecto> consumirEfectos() {
        synchronized (efectos) {
            List<Efecto> copia = List.copyOf(efectos);
            efectos.clear();
            return copia;
        }
    }

    public synchronized List<Entidad> obtenerEntidadesCopia() {
        return new ArrayList<>(entidades);
    }

    public String getNombreJugador() {
        return nombreJugador;
    }

    public boolean isDosJugadores() {
        return dosJugadores;
    }

    public Jugador getJugadorAzul() {
        return jugadorAzul;
    }

    public Jugador getJugadorAmarillo() {
        return jugadorAmarillo;
    }

    public synchronized Jugador getJugadorColgado() {
        return getJugadorColgadoInterno();
    }

    private Jugador getJugadorColgadoInterno() {
        if (jugadorAzul.isColgando()) {
            return jugadorAzul;
        }
        return jugadorAmarillo.isColgando() ? jugadorAmarillo : null;
    }

    private int pasoMovimiento() {
        return getJugadorColgadoInterno() == null ? PASO_NORMAL : PASO_SOGA_TENSA;
    }

    public List<Plataforma> getPlataformas() {
        return plataformas;
    }

    public Marcador getMarcador() {
        return marcador;
    }

    public PoderActivo getPoder() {
        return poder;
    }

    public int getTick() {
        return tick;
    }

    public double getVelocidadBase() {
        return velocidadBase;
    }
}
