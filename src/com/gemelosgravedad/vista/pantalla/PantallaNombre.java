package com.gemelosgravedad.vista.pantalla;

import com.gemelosgravedad.modelo.datos.Puntaje;
import com.gemelosgravedad.vista.componente.BotonEstilo;
import com.gemelosgravedad.vista.componente.EstiloVisual;
import com.gemelosgravedad.vista.componente.PanelTarjeta;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public final class PantallaNombre extends PantallaBase {

    private static final long serialVersionUID = 1L;

    private static final int ALTO_PANEL = 350;
    private static final int ALTO_PANEL_2P = 450;
    private static final int ANCHO_FORMULARIO = 552;
    private static final int ANCHO_CAMPO = 480;
    private static final int ALTO_CAMPO = 58;
    private static final int ANCHO_BOTON = 226;
    private static final int ALTO_BOTON = 50;

    private final JTextField campoNombre;

    private final JTextField campoNombre2;

    private final JLabel etiquetaError;

    private final BotonEstilo botonJugar;

    private final BotonEstilo botonVolver;

    private JPanel bloqueJugador2;

    private JLabel cabeceraFormulario;

    private JLabel pista;

    private PanelTarjeta formulario;

    private boolean dosJugadores;

    public PantallaNombre() {
        super();
        campoNombre = new JTextField();
        campoNombre2 = new JTextField();
        etiquetaError = new JLabel(" ");
        botonJugar = new BotonEstilo("COMENZAR", EstiloVisual.NEGRO,
                ANCHO_BOTON, ALTO_BOTON);
        botonVolver = new BotonEstilo("VOLVER", EstiloVisual.BLANCO_BORDE,
                ANCHO_BOTON, ALTO_BOTON);
        montar("", "", "", crearCentro(),
                "", "");
        configurarModo(false);
    }

    private JPanel crearCentro() {
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        centro.setBorder(BorderFactory.createEmptyBorder(32, 62, 32, 62));

        GridBagConstraints c = new GridBagConstraints();
        c.gridy = 0;
        c.anchor = GridBagConstraints.CENTER;
        c.weightx = 1;
        c.weighty = 1;
        centro.add(crearFormulario(), c);
        return centro;
    }

    private JPanel crearFormulario() {
        formulario = new PanelTarjeta(EstiloVisual.BLANCO,
                EstiloVisual.NEGRO);
        formulario.setLayout(new BoxLayout(formulario, BoxLayout.Y_AXIS));
        formulario.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        formulario.setPreferredSize(new Dimension(ANCHO_FORMULARIO, ALTO_PANEL));

        cabeceraFormulario = new JLabel("Identificaci\u00f3n del jugador");
        cabeceraFormulario.setOpaque(true);
        cabeceraFormulario.setBackground(EstiloVisual.NEGRO);
        cabeceraFormulario.setForeground(EstiloVisual.BLANCO);
        cabeceraFormulario.setFont(EstiloVisual.titulo(13));
        cabeceraFormulario.setBorder(BorderFactory.createEmptyBorder(7, 18, 7, 18));
        cabeceraFormulario.setAlignmentX(Component.LEFT_ALIGNMENT);
        cabeceraFormulario.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        formulario.add(cabeceraFormulario);

        JPanel cuerpo = new JPanel();
        cuerpo.setOpaque(false);
        cuerpo.setLayout(new BoxLayout(cuerpo, BoxLayout.Y_AXIS));
        cuerpo.setBorder(BorderFactory.createEmptyBorder(16, 28, 16, 30));
        cuerpo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel bloqueJugador1 = new JPanel();
        bloqueJugador1.setOpaque(false);
        bloqueJugador1.setLayout(new BoxLayout(bloqueJugador1, BoxLayout.Y_AXIS));
        bloqueJugador1.setAlignmentX(Component.LEFT_ALIGNMENT);
        bloqueJugador1.add(crearEtiqueta("NOMBRE"));
        bloqueJugador1.add(Box.createVerticalStrut(5));
        configurarCampo(campoNombre);
        bloqueJugador1.add(campoNombre);
        bloqueJugador1.add(Box.createVerticalStrut(4));
        pista = new JLabel("1 A " + Puntaje.NOMBRE_MAXIMO + " CARACTERES.");
        configurarPista(pista);
        bloqueJugador1.add(pista);
        cuerpo.add(bloqueJugador1);

        bloqueJugador2 = new JPanel();
        bloqueJugador2.setOpaque(false);
        bloqueJugador2.setLayout(new BoxLayout(bloqueJugador2, BoxLayout.Y_AXIS));
        bloqueJugador2.setAlignmentX(Component.LEFT_ALIGNMENT);
        bloqueJugador2.add(Box.createVerticalStrut(10));
        bloqueJugador2.add(crearEtiqueta("JUGADOR 2"));
        bloqueJugador2.add(Box.createVerticalStrut(5));
        configurarCampo(campoNombre2);
        bloqueJugador2.add(campoNombre2);
        bloqueJugador2.add(Box.createVerticalStrut(4));
        JLabel pista2 = new JLabel("MAXIMO 12. EL EQUIPO: 20 CARACTERES.");
        configurarPista(pista2);
        bloqueJugador2.add(pista2);
        cuerpo.add(bloqueJugador2);

        cuerpo.add(Box.createVerticalStrut(6));
        etiquetaError.setFont(EstiloVisual.mono(11));
        etiquetaError.setForeground(EstiloVisual.ROJO);
        etiquetaError.setAlignmentX(Component.LEFT_ALIGNMENT);
        etiquetaError.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));
        cuerpo.add(etiquetaError);
        cuerpo.add(Box.createVerticalStrut(10));

        JPanel filaBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        filaBotones.setOpaque(false);
        filaBotones.setAlignmentX(Component.LEFT_ALIGNMENT);
        filaBotones.add(botonJugar);
        filaBotones.add(botonVolver);
        cuerpo.add(filaBotones);

        formulario.add(cuerpo);
        return formulario;
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(EstiloVisual.mono(11));
        etiqueta.setForeground(EstiloVisual.GRIS);
        etiqueta.setAlignmentX(Component.LEFT_ALIGNMENT);
        return etiqueta;
    }

    private void configurarCampo(JTextField campo) {
        campo.setFont(EstiloVisual.mono(23));
        campo.setForeground(EstiloVisual.NEGRO);
        campo.setCaretColor(EstiloVisual.NEGRO);
        campo.setBackground(EstiloVisual.PAPEL);
        campo.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(EstiloVisual.GRIS_CLARO, 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, ALTO_CAMPO));
        campo.setPreferredSize(new Dimension(ANCHO_CAMPO, ALTO_CAMPO));
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void configurarPista(JLabel etiqueta) {
        etiqueta.setFont(EstiloVisual.monoNormal(11));
        etiqueta.setForeground(EstiloVisual.GRIS);
        etiqueta.setAlignmentX(Component.LEFT_ALIGNMENT);
        etiqueta.setMaximumSize(new Dimension(Integer.MAX_VALUE, 17));
    }

    private void configurarModo(boolean dosJugadores) {
        this.dosJugadores = dosJugadores;
        bloqueJugador2.setVisible(dosJugadores);
        cabeceraFormulario.setText(dosJugadores ? "JUGADORES" : "JUGADOR");
        pista.setText(dosJugadores
                ? "MAXIMO 12 CARACTERES CADA UNO."
                : "1 A " + Puntaje.NOMBRE_MAXIMO + " CARACTERES.");
        formulario.setPreferredSize(new Dimension(ANCHO_FORMULARIO,
                dosJugadores ? ALTO_PANEL_2P : ALTO_PANEL));
        revalidate();
        repaint();
    }

    public void preparar(boolean dosJugadores) {
        campoNombre.setText("");
        campoNombre2.setText("");
        etiquetaError.setText(" ");
        configurarModo(dosJugadores);
        SwingUtilities.invokeLater(campoNombre::requestFocusInWindow);
    }

    public String getNombre() {
        return campoNombre.getText();
    }

    public String getNombre2() {
        return campoNombre2.getText();
    }

    public void mostrarError(String mensaje) {
        etiquetaError.setText(mensaje);
        JTextField destino = campoNombre.getText().isBlank()
                ? campoNombre
                : (dosJugadores && campoNombre2.getText().isBlank()
                   ? campoNombre2 : campoNombre);
        destino.requestFocusInWindow();
    }

    public void alJugar(ActionListener oyente) {
        botonJugar.addActionListener(oyente);
    }

    public void alVolver(ActionListener oyente) {
        botonVolver.addActionListener(oyente);
    }
}
