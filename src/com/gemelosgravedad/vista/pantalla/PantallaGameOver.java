package com.gemelosgravedad.vista.pantalla;

import com.gemelosgravedad.modelo.datos.Puntaje;
import com.gemelosgravedad.vista.componente.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public final class PantallaGameOver extends PantallaBase {

    private static final long serialVersionUID = 1L;

    private static final int ANCHO_CARTEL = 414;
    private static final int ANCHO_RESULTADOS = 444;
    private static final int ALTO_PANEL = 430;
    private static final int ANCHO_BOTON = 352;
    private static final int ALTO_BOTON = 52;

    private final JLabel etiquetaNombre;

    private final JLabel rotuloNombre;

    private final JLabel etiquetaPuntos;

    private final JLabel etiquetaTiempo;

    private final BotonEstilo botonReiniciar;

    private final BotonEstilo botonMenu;

    private final BotonEstilo botonTop3;

    public PantallaGameOver() {
        super();
        etiquetaNombre = new JLabel("—");
        rotuloNombre = new JLabel("JUGADOR");
        etiquetaPuntos = new JLabel("0", SwingConstants.LEFT);
        etiquetaTiempo = new JLabel("TIEMPO: 00:00");
        botonReiniciar = new BotonEstilo("REINICIAR", EstiloVisual.NEGRO,
                ANCHO_BOTON, ALTO_BOTON);
        botonTop3 = new BotonEstilo("TOP 3", EstiloVisual.NEGRO,
                ANCHO_BOTON, ALTO_BOTON);
        botonMenu = new BotonEstilo("MENÚ PRINCIPAL", EstiloVisual.BLANCO_BORDE,
                ANCHO_BOTON, ALTO_BOTON);
        montar("", "", "", crearCentro(), "", "");
    }

    private JPanel crearCentro() {
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        centro.setBorder(BorderFactory.createEmptyBorder(26, 56, 22, 56));

        GridBagConstraints c = new GridBagConstraints();
        c.gridy = 0;
        c.anchor = GridBagConstraints.CENTER;
        c.weighty = 1;
        c.insets = new Insets(0, 0, 0, 28);
        centro.add(crearCartel(), c);

        c.gridx = 1;
        c.insets = new Insets(0, 0, 0, 0);
        centro.add(crearResultados(), c);
        return centro;
    }

    private JPanel crearCartel() {
        PanelTarjeta cartel = new PanelTarjeta(EstiloVisual.NEGRO,
                EstiloVisual.GRIS_CLARO);
        cartel.setLayout(new BoxLayout(cartel, BoxLayout.Y_AXIS));
        cartel.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 30));
        cartel.setPreferredSize(new Dimension(ANCHO_CARTEL, ALTO_PANEL));

        Texto linea1 = new Texto("GAME", EstiloVisual.titulo(56),
                EstiloVisual.BLANCO);
        linea1.setAlineacion(SwingConstants.LEFT);
        linea1.setAlignmentX(Component.LEFT_ALIGNMENT);
        cartel.add(linea1);

        Texto linea2 = new Texto("OVER", EstiloVisual.titulo(56),
                EstiloVisual.GRIS_CLARO);
        linea2.setAlineacion(SwingConstants.LEFT);
        linea2.setAlignmentX(Component.LEFT_ALIGNMENT);
        cartel.add(linea2);
        cartel.add(Box.createVerticalStrut(14));

        JPanel regla = new JPanel();
        regla.setBackground(EstiloVisual.CARBON_CLARO);
        regla.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        regla.setPreferredSize(new Dimension(300, 1));
        regla.setAlignmentX(Component.LEFT_ALIGNMENT);
        cartel.add(regla);
        cartel.add(Box.createVerticalGlue());

        JPanel marcas = new JPanel();
        marcas.setOpaque(false);
        marcas.setLayout(new BoxLayout(marcas, BoxLayout.X_AXIS));
        marcas.setAlignmentX(Component.LEFT_ALIGNMENT);
        for (int i = 0; i < 3; i++) {
            JLabel marca = new JLabel("X", SwingConstants.CENTER);
            marca.setOpaque(true);
            marca.setBackground(EstiloVisual.CARBON_CLARO);
            marca.setForeground(EstiloVisual.GRIS_CLARO);
            marca.setFont(EstiloVisual.titulo(16));
            marca.setPreferredSize(new Dimension(34, 34));
            marca.setMinimumSize(new Dimension(34, 34));
            marca.setMaximumSize(new Dimension(34, 34));
            marcas.add(marca);
            if (i < 2) {
                marcas.add(Box.createHorizontalStrut(8));
            }
        }
        marcas.add(Box.createHorizontalGlue());
        cartel.add(marcas);
        return cartel;
    }

    private JPanel crearResultados() {
        PanelTarjeta resultados = new PanelTarjeta(EstiloVisual.BLANCO,
                EstiloVisual.NEGRO);
        resultados.setLayout(new BoxLayout(resultados, BoxLayout.Y_AXIS));
        resultados.setBorder(BorderFactory.createEmptyBorder(22, 28, 22, 34));
        resultados.setPreferredSize(new Dimension(ANCHO_RESULTADOS, ALTO_PANEL));

        rotuloNombre.setFont(EstiloVisual.mono(10));
        rotuloNombre.setForeground(EstiloVisual.GRIS);
        rotuloNombre.setAlignmentX(Component.LEFT_ALIGNMENT);
        resultados.add(rotuloNombre);
        resultados.add(Box.createVerticalStrut(4));

        etiquetaNombre.setFont(EstiloVisual.titulo(23));
        etiquetaNombre.setForeground(EstiloVisual.NEGRO);
        etiquetaNombre.setAlignmentX(Component.LEFT_ALIGNMENT);
        etiquetaNombre.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        resultados.add(etiquetaNombre);
        resultados.add(Box.createVerticalStrut(12));

        JLabel rotuloPuntos = BarraNavegacion.chip("PUNTAJE FINAL",
                EstiloVisual.NEGRO, EstiloVisual.AMARILLO);
        rotuloPuntos.setFont(EstiloVisual.titulo(11));
        rotuloPuntos.setAlignmentX(Component.LEFT_ALIGNMENT);
        resultados.add(rotuloPuntos);
        resultados.add(Box.createVerticalStrut(6));

        etiquetaPuntos.setOpaque(true);
        etiquetaPuntos.setBackground(EstiloVisual.NEGRO);
        etiquetaPuntos.setForeground(EstiloVisual.AMARILLO);
        etiquetaPuntos.setFont(EstiloVisual.titulo(52));
        etiquetaPuntos.setBorder(BorderFactory.createEmptyBorder(0, 14, 4, 14));
        etiquetaPuntos.setAlignmentX(Component.LEFT_ALIGNMENT);
        etiquetaPuntos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));
        resultados.add(etiquetaPuntos);
        resultados.add(Box.createVerticalStrut(10));

        etiquetaTiempo.setFont(EstiloVisual.mono(12));
        etiquetaTiempo.setForeground(EstiloVisual.NEGRO);
        etiquetaTiempo.setAlignmentX(Component.LEFT_ALIGNMENT);
        etiquetaTiempo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 18));
        resultados.add(etiquetaTiempo);
        resultados.add(Box.createVerticalGlue());

        JPanel zonaBotones = new JPanel();
        zonaBotones.setOpaque(false);
        zonaBotones.setLayout(new BoxLayout(zonaBotones, BoxLayout.Y_AXIS));
        zonaBotones.setAlignmentX(Component.LEFT_ALIGNMENT);
        zonaBotones.add(botonReiniciar);
        zonaBotones.add(Box.createVerticalStrut(12));
        zonaBotones.add(botonMenu);
        zonaBotones.add(Box.createVerticalStrut(12));
        zonaBotones.add(botonTop3);
        zonaBotones.setMaximumSize(new Dimension(359, 130));
        resultados.add(zonaBotones);
        return resultados;
    }

    public void setDatos(Puntaje resultado) {
        if (resultado == null) {
            return;
        }
        etiquetaNombre.setText(resultado.getNombre());
        etiquetaPuntos.setText(String.valueOf(resultado.getPuntos()));
        etiquetaTiempo.setText("TIEMPO: " + resultado.getTiempoTexto());
    }

    public void setDatos(Puntaje resultado, boolean dosJugadores) {
        rotuloNombre.setText(dosJugadores ? "EQUIPO" : "JUGADOR");
        setDatos(resultado);
    }

    public void alReiniciar(ActionListener oyente) {
        botonReiniciar.addActionListener(oyente);
    }

    public void alTop3(ActionListener oyente) {
        botonTop3.addActionListener(oyente);
    }

    public void alMenu(ActionListener oyente) {
        botonMenu.addActionListener(oyente);
    }
}
