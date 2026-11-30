package com.gemelosgravedad.controlador;

import com.gemelosgravedad.modelo.datos.Puntaje;
import com.gemelosgravedad.modelo.datos.RegistroPartida;
import com.gemelosgravedad.recursos.GestorSonidos;
import com.gemelosgravedad.vista.VentanaPrincipal;

import javax.swing.*;

public final class ControladorNavegacion {

    private final VentanaPrincipal ventana;
    private final ControladorPuntajes puntajes;
    private final ControladorJuego juego;
    private String nombreActual = "";
    private volatile boolean dosJugadores;

    public ControladorNavegacion() {
        ventana = new VentanaPrincipal();
        puntajes = new ControladorPuntajes();
        juego = new ControladorJuego(ventana.getPanelJuego(), this);
        conectarEventos();
        ventana.setVisible(true);
        GestorSonidos.reproducirMusica();
    }

    private void conectarEventos() {
        conectarBienvenida();
        conectarModo();
        conectarInstrucciones();
        conectarNombre();
        conectarGameOver();
        conectarTop3();
    }

    private void conectarBienvenida() {
        ventana.getPantallaBienvenida().alJugar(e -> ventana.mostrarModo());
        ventana.getPantallaBienvenida().alInstrucciones(e -> ventana.mostrarInstrucciones());
        ventana.getPantallaBienvenida().alTop3(e -> abrirTop3());
        ventana.getPantallaBienvenida().alSalir(e -> {
            GestorSonidos.detenerMusica();
            ventana.dispose();
            System.exit(0);
        });
    }

    private void conectarModo() {
        ventana.getPantallaModo().alUnJugador(e -> abrirNombre(false));
        ventana.getPantallaModo().alDosJugadores(e -> abrirNombre(true));
        ventana.getPantallaModo().alVolver(e -> ventana.mostrarBienvenida());
    }

    private void abrirNombre(boolean dosJugadores) {
        this.dosJugadores = dosJugadores;
        ventana.mostrarNombre(dosJugadores);
    }

    private void conectarInstrucciones() {
        ventana.getPantallaInstrucciones().alVolver(e -> ventana.mostrarBienvenida());
    }

    private void conectarNombre() {
        ventana.getPantallaNombre().alJugar(e -> intentarComenzar());
        ventana.getPantallaNombre().alVolver(e -> ventana.mostrarModo());
    }

    private void conectarGameOver() {
        ventana.getPantallaGameOver().alReiniciar(
                e -> empezarPartida(nombreActual, dosJugadores));
        ventana.getPantallaGameOver().alMenu(e -> ventana.mostrarBienvenida());
        ventana.getPantallaGameOver().alTop3(e -> abrirTop3());
    }

    private void conectarTop3() {
        ventana.getPantallaTop3().alVolver(e -> ventana.mostrarBienvenida());
    }

    private void intentarComenzar() {
        String nombre1 = ventana.getPantallaNombre().getNombre().trim();
        if (nombre1.isEmpty()) {
            ventana.getPantallaNombre().mostrarError(
                    "Escribe el nombre del jugador 1.");
            return;
        }
        if (!dosJugadores) {
            if (nombre1.length() > Puntaje.NOMBRE_MAXIMO) {
                ventana.getPantallaNombre().mostrarError(
                        "El nombre admite maximo " + Puntaje.NOMBRE_MAXIMO
                                + " caracteres.");
                return;
            }
            nombreActual = nombre1;
            empezarPartida(nombreActual, false);
            return;
        }

        String nombre2 = ventana.getPantallaNombre().getNombre2().trim();
        if (nombre2.isEmpty()) {
            ventana.getPantallaNombre().mostrarError(
                    "Escribe el nombre del jugador 2.");
            return;
        }
        if (nombre1.length() > Puntaje.NOMBRE_MAXIMO_2P
                || nombre2.length() > Puntaje.NOMBRE_MAXIMO_2P) {
            ventana.getPantallaNombre().mostrarError(
                    "Cada nombre admite maximo " + Puntaje.NOMBRE_MAXIMO_2P
                            + " caracteres.");
            return;
        }
        String equipo = nombre1 + " + " + nombre2;
        if (equipo.length() > Puntaje.NOMBRE_MAXIMO) {
            ventana.getPantallaNombre().mostrarError(
                    "Los dos nombres juntos admiten maximo "
                            + Puntaje.NOMBRE_MAXIMO + " caracteres.");
            return;
        }
        nombreActual = equipo;
        empezarPartida(nombreActual, true);
    }

    private void empezarPartida(String nombre, boolean dosJugadores) {
        this.dosJugadores = dosJugadores;
        ventana.mostrarJuego();
        juego.iniciarPartida(nombre, dosJugadores);
    }

    private void abrirTop3() {
        Thread hilo = new Thread(() -> {
            RegistroPartida registro = puntajes.cargar();
            SwingUtilities.invokeLater(() -> {
                ventana.getPantallaTop3().mostrarTop(registro.obtenerTop3());
                ventana.mostrarTop3();
            });
        }, "cargar-top3");
        hilo.start();
    }

    public void mostrarGameOver(String nombre, int puntos, int segundos) {
        boolean equipo = dosJugadores;
        Puntaje resultado = new Puntaje(nombre, puntos, segundos,
                puntajes.obtenerFechaActual());
        Thread hilo = new Thread(() -> puntajes.guardar(resultado), "guardar-puntaje");
        hilo.start();
        SwingUtilities.invokeLater(() -> {
            ventana.getPantallaGameOver().setDatos(resultado, equipo);
            ventana.mostrarGameOver();
        });
    }

    public void volverAlMenu() {
        ventana.mostrarBienvenida();
    }
}
