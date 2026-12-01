package com.gemelosgravedad.controlador;

import com.gemelosgravedad.modelo.datos.Efecto;
import com.gemelosgravedad.modelo.entidades.Jugador;
import com.gemelosgravedad.modelo.juego.EstadoJuego;
import com.gemelosgravedad.recursos.GestorSonidos;
import com.gemelosgravedad.vista.PanelJuego;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.List;

// Conecta el teclado, los hilos y el estado de la partida.
public final class ControladorJuego implements KeyListener {

    private final PanelJuego panel;
    private final ControladorNavegacion navegacion;
    private final TemporizadoresJuego temporizadores;
    private final EntradaJugador entradaP1 = new EntradaJugador();
    private final EntradaJugador entradaP2 = new EntradaJugador();

    private EstadoJuego estado;
    private HiloJuego hiloJuego;
    private HiloGenerador hiloGenerador;
    private Thread hebraJuego;
    private Thread hebraGenerador;

    private volatile String nombreJugador = "";
    private volatile boolean dosJugadores;
    private volatile boolean partidaActiva;

    public ControladorJuego(PanelJuego panel, ControladorNavegacion navegacion) {
        this.panel = panel;
        this.navegacion = navegacion;
        this.temporizadores = new TemporizadoresJuego(panel);
        panel.setFocusable(true);
        panel.addKeyListener(this);
    }

    public void iniciarPartida(String nombre) {
        iniciarPartida(nombre, false);
    }

    public void iniciarPartida(String nombre, boolean dosJugadores) {
        detener();
        nombreJugador = nombre;
        this.dosJugadores = dosJugadores;
        estado = new EstadoJuego(nombre, dosJugadores);
        panel.setEstado(estado);
        panel.setPausado(false);
        entradaP1.reiniciar();
        entradaP2.reiniciar();
        partidaActiva = true;
        temporizadores.setEstado(estado);

        hiloJuego = new HiloJuego(this, panel, estado);
        hiloGenerador = new HiloGenerador(estado);
        hebraJuego = new Thread(hiloJuego, "HiloJuego");
        hebraJuego.start();
        hebraGenerador = new Thread(hiloGenerador, "HiloGenerador");
        hebraGenerador.start();
        temporizadores.iniciar();
        panel.repaint();
        panel.pedirFoco();
    }

    public boolean pasoJuego(EstadoJuego esperado) {
        EstadoJuego actual = estado;
        if (actual == null || actual != esperado || !partidaActiva) {
            return false;
        }
        if (dosJugadores) {
            actual.mover(actual.getJugadorAzul(), entradaP1.getDireccion());
            actual.mover(actual.getJugadorAmarillo(), entradaP2.getDireccion());
        } else {
            actual.mover(entradaP1.getDireccion());
        }
        actual.actualizar();
        reproducirEfectos(actual);

        if (actual.getMarcador().isJuegoTerminado()) {
            finalizarPartida(actual);
            return false;
        }
        return true;
    }

    private void reproducirEfectos(EstadoJuego actual) {
        List<Efecto> efectos = actual.consumirEfectos();
        for (Efecto efecto : efectos) {
            if (efecto != Efecto.GAME_OVER) {
                GestorSonidos.reproducir(efecto.getClaveSonido());
            }
        }
    }

    private void finalizarPartida(EstadoJuego actual) {
        if (!partidaActiva) {
            return;
        }
        partidaActiva = false;
        temporizadores.detener();
        detenerHilos(false);
        GestorSonidos.reproducir(Efecto.GAME_OVER.getClaveSonido());
        navegacion.mostrarGameOver(nombreJugador,
                actual.getMarcador().getPuntaje(),
                actual.getMarcador().getSegundos());
    }

    private void alternarPausa() {
        temporizadores.alternarPausa();
        boolean pausado = temporizadores.isPausado();
        if (pausado) {
            entradaP1.reiniciar();
            entradaP2.reiniciar();
        }
        panel.setPausado(pausado);
        if (hiloGenerador != null) {
            hiloGenerador.setPausado(pausado);
        }
        panel.repaint();
        panel.pedirFoco();
    }

    private void abandonarPartida() {
        detener();
        panel.setPausado(false);
        navegacion.volverAlMenu();
    }

    public void detener() {
        partidaActiva = false;
        temporizadores.detener();
        entradaP1.reiniciar();
        entradaP2.reiniciar();
        detenerHilos(true);
    }

    private void detenerHilos(boolean interrumpirJuego) {
        if (hiloJuego != null) {
            hiloJuego.detener();
        }
        if (hiloGenerador != null) {
            hiloGenerador.detener();
        }
        if (interrumpirJuego && hebraJuego != null) {
            hebraJuego.interrupt();
        }
        if (hebraGenerador != null) {
            hebraGenerador.interrupt();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (!partidaActiva) {
            return;
        }
        int tecla = e.getKeyCode();
        if (tecla == KeyEvent.VK_P) {
            alternarPausa();
            return;
        }
        if (tecla == KeyEvent.VK_ESCAPE) {
            abandonarPartida();
            return;
        }
        if (temporizadores.isPausado()) {
            return;
        }
        if (dosJugadores) {
            teclasDosJugadores(tecla);
        } else {
            teclasUnJugador(tecla);
        }
    }

    private void teclasUnJugador(int tecla) {
        switch (tecla) {
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                entradaP1.presionarIzquierda();
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                entradaP1.presionarDerecha();
                break;
            case KeyEvent.VK_SPACE:
                saltar();
                break;
            default:
                break;
        }
    }

    private void saltar() {
        if (!entradaP1.intentarSalto()) {
            return;
        }
        EstadoJuego actual = estado;
        if (actual != null && actual.saltar()) {
            GestorSonidos.reproducir(GestorSonidos.SALTO);
        }
    }

    private void teclasDosJugadores(int tecla) {
        switch (tecla) {
            case KeyEvent.VK_A:
                entradaP1.presionarIzquierda();
                break;
            case KeyEvent.VK_D:
                entradaP1.presionarDerecha();
                break;
            case KeyEvent.VK_W:
                if (entradaP1.intentarSalto() && estado != null) {
                    saltarCon(estado.getJugadorAzul());
                }
                break;
            case KeyEvent.VK_LEFT:
                entradaP2.presionarIzquierda();
                break;
            case KeyEvent.VK_RIGHT:
                entradaP2.presionarDerecha();
                break;
            case KeyEvent.VK_UP:
                if (entradaP2.intentarSalto() && estado != null) {
                    saltarCon(estado.getJugadorAmarillo());
                }
                break;
            default:
                break;
        }
    }

    private void saltarCon(Jugador jugador) {
        EstadoJuego actual = estado;
        if (actual != null && actual.saltar(jugador)) {
            GestorSonidos.reproducir(GestorSonidos.SALTO);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int tecla = e.getKeyCode();
        if (dosJugadores) {
            switch (tecla) {
                case KeyEvent.VK_A:
                    entradaP1.soltarIzquierda();
                    break;
                case KeyEvent.VK_D:
                    entradaP1.soltarDerecha();
                    break;
                case KeyEvent.VK_W:
                    entradaP1.soltarSalto();
                    break;
                case KeyEvent.VK_LEFT:
                    entradaP2.soltarIzquierda();
                    break;
                case KeyEvent.VK_RIGHT:
                    entradaP2.soltarDerecha();
                    break;
                case KeyEvent.VK_UP:
                    entradaP2.soltarSalto();
                    break;
                default:
                    break;
            }
            return;
        }
        switch (tecla) {
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                entradaP1.soltarIzquierda();
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                entradaP1.soltarDerecha();
                break;
            case KeyEvent.VK_SPACE:
                entradaP1.soltarSalto();
                break;
            default:
                break;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Sin accion: solo se reacciona a pulsaciones y liberaciones.
    }

    public boolean isPausado() {
        return temporizadores.isPausado();
    }

    public boolean isPartidaActiva() {
        return partidaActiva;
    }
}
