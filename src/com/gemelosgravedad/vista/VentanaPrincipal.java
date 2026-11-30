package com.gemelosgravedad.vista;

import com.gemelosgravedad.modelo.juego.EstadoJuego;
import com.gemelosgravedad.recursos.GestorRecursos;
import com.gemelosgravedad.vista.pantalla.*;

import javax.swing.*;
import java.awt.*;

// Ventana única que cambia entre las pantallas del juego.
public final class VentanaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final String BIENVENIDA = "BIENVENIDA";
    private static final String INSTRUCCIONES = "INSTRUCCIONES";
    private static final String MODO = "MODO";
    private static final String NOMBRE = "NOMBRE";
    private static final String JUEGO = "JUEGO";
    private static final String GAME_OVER = "GAME_OVER";
    private static final String TOP3 = "TOP3";

    private final CardLayout tarjetas;

    private final JPanel contenedor;

    private final PantallaBienvenida pantallaBienvenida;

    private final PantallaInstrucciones pantallaInstrucciones;

    private final PantallaModo pantallaModo;

    private final PantallaNombre pantallaNombre;

    private final PanelJuego panelJuego;

    private final PantallaGameOver pantallaGameOver;

    private final PantallaTop3 pantallaTop3;

    public VentanaPrincipal() {
        super("BESSONS DE GRAVETAT");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        Image icono = GestorRecursos.cargarImagen("sprites/jugador_azul_1.png");
        if (icono != null) {
            setIconImage(icono);
        }

        tarjetas = new CardLayout();
        contenedor = new JPanel(tarjetas);
        contenedor.setPreferredSize(new Dimension(EstadoJuego.ANCHO,
                EstadoJuego.ALTO));

        pantallaBienvenida = new PantallaBienvenida();
        pantallaInstrucciones = new PantallaInstrucciones();
        pantallaModo = new PantallaModo();
        pantallaNombre = new PantallaNombre();
        panelJuego = new PanelJuego();
        pantallaGameOver = new PantallaGameOver();
        pantallaTop3 = new PantallaTop3();

        contenedor.add(pantallaBienvenida, BIENVENIDA);
        contenedor.add(pantallaInstrucciones, INSTRUCCIONES);
        contenedor.add(pantallaModo, MODO);
        contenedor.add(pantallaNombre, NOMBRE);
        contenedor.add(panelJuego, JUEGO);
        contenedor.add(pantallaGameOver, GAME_OVER);
        contenedor.add(pantallaTop3, TOP3);

        setContentPane(contenedor);
        pack();
        setLocationRelativeTo(null);
        mostrarBienvenida();
    }

    public void mostrarBienvenida() {
        tarjetas.show(contenedor, BIENVENIDA);
    }

    public void mostrarInstrucciones() {
        tarjetas.show(contenedor, INSTRUCCIONES);
    }

    public void mostrarModo() {
        tarjetas.show(contenedor, MODO);
    }

    public void mostrarNombre(boolean dosJugadores) {
        pantallaNombre.preparar(dosJugadores);
        tarjetas.show(contenedor, NOMBRE);
    }

    public void mostrarJuego() {
        tarjetas.show(contenedor, JUEGO);
        panelJuego.pedirFoco();
    }

    public void mostrarGameOver() {
        tarjetas.show(contenedor, GAME_OVER);
    }

    public void mostrarTop3() {
        tarjetas.show(contenedor, TOP3);
    }

    public PantallaBienvenida getPantallaBienvenida() {
        return pantallaBienvenida;
    }

    public PantallaInstrucciones getPantallaInstrucciones() {
        return pantallaInstrucciones;
    }

    public PantallaModo getPantallaModo() {
        return pantallaModo;
    }

    public PantallaNombre getPantallaNombre() {
        return pantallaNombre;
    }

    public PanelJuego getPanelJuego() {
        return panelJuego;
    }

    public PantallaGameOver getPantallaGameOver() {
        return pantallaGameOver;
    }

    public PantallaTop3 getPantallaTop3() {
        return pantallaTop3;
    }
}
