package com.gemelosgravedad.vista.pantalla;

import com.gemelosgravedad.recursos.GestorRecursos;
import com.gemelosgravedad.vista.componente.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.Serial;

/**
 * Pantalla de bienvenida: cartel negro y menu de cuatro acciones.
 *
 * <p>El cartel resume la propuesta del juego y el menu da acceso a la partida,
 * las instrucciones, los records y la salida.</p>
 */
public final class PantallaBienvenida extends PantallaBase {

    @Serial
    private static final long serialVersionUID = 1L;

    private static final String RUTA_LOGO = "imagenes/logo_uam.png";
    private static final String MATERIA = "Programación Orientada a Objetos";
    private static final String INTEGRANTES = "Sergio Andrés Naranjo Benavides";
    private static final int ANCHO_POSTER = 500;
    private static final int ALTO_POSTER = 404;
    private static final int ANCHO_MENU = 348;
    private static final int ANCHO_BOTON = 340;
    private static final int ALTO_BOTON = 62;
    private static final int ALTO_LOGO = 34;
    private static final int ANCHO_LOGO_MAXIMO = 140;

    /**
     * Boton que inicia el flujo de nueva partida.
     */
    private final BotonEstilo botonJugar;

    /**
     * Boton que abre el manual de operaciones.
     */
    private final BotonEstilo botonInstrucciones;

    /**
     * Boton que abre la tabla de records.
     */
    private final BotonEstilo botonTop3;

    /**
     * Boton que cierra la aplicacion.
     */
    private final BotonEstilo botonSalir;

    /**
     * Crea la pantalla de bienvenida y sus cuatro acciones.
     */
    public PantallaBienvenida() {
        super();
        botonJugar = new BotonEstilo("JUGAR", EstiloVisual.NEGRO,
                ANCHO_BOTON, ALTO_BOTON);
        botonInstrucciones = new BotonEstilo("INSTRUCCIONES", EstiloVisual.BLANCO_BORDE,
                ANCHO_BOTON, ALTO_BOTON);
        botonTop3 = new BotonEstilo("TOP 3", EstiloVisual.BLANCO_BORDE,
                ANCHO_BOTON, ALTO_BOTON);
        botonSalir = new BotonEstilo("SALIR", EstiloVisual.BLANCO_BORDE,
                ANCHO_BOTON, ALTO_BOTON);
        montar("", "", MATERIA, crearCentro(), INTEGRANTES,
                "1 o 2 jugadores · Teclado o mando");
    }

    /**
     * Crea el cartel y el menu.
     *
     * @return contenedor central
     */
    private JPanel crearCentro() {
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        centro.setBorder(BorderFactory.createEmptyBorder(22, 40, 24, 40));

        GridBagConstraints c = new GridBagConstraints();
        c.gridy = 0;
        c.anchor = GridBagConstraints.CENTER;
        c.weightx = 1;
        c.weighty = 1;
        c.insets = new Insets(0, 0, 0, 28);
        centro.add(crearPoster(), c);

        c.gridx = 1;
        c.weightx = 0;
        c.insets = new Insets(0, 0, 0, 0);
        centro.add(crearMenu(), c);
        return centro;
    }

    /**
     * Crea el cartel con el titulo y la leyenda.
     *
     * @return cartel de bienvenida
     */
    private JPanel crearPoster() {
        JPanel poster = crearMarcoPoster();

        JPanel filaSellos = new JPanel(new BorderLayout());
        filaSellos.setOpaque(false);
        filaSellos.setAlignmentX(Component.LEFT_ALIGNMENT);
        filaSellos.add(crearLogo(), BorderLayout.EAST);
        filaSellos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        poster.add(filaSellos);
        poster.add(Box.createVerticalStrut(16));

        Texto titulo = new Texto("BESSONS", EstiloVisual.titulo(56),
                EstiloVisual.BLANCO);
        titulo.setAlineacion(SwingConstants.LEFT);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        poster.add(titulo);

        Texto subtitulo = new Texto("DE GRAVETAT", EstiloVisual.titulo(40),
                EstiloVisual.GRIS_CLARO);
        subtitulo.setAlineacion(SwingConstants.LEFT);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        poster.add(subtitulo);
        poster.add(Box.createVerticalStrut(14));

        JPanel linea = new JPanel();
        linea.setBackground(EstiloVisual.CARBON_CLARO);
        linea.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        linea.setPreferredSize(new Dimension(400, 1));
        linea.setAlignmentX(Component.LEFT_ALIGNMENT);
        poster.add(linea);
        poster.add(Box.createVerticalStrut(14));

        JLabel lema = new JLabel("Dos gemelos. Una soga. Una gravedad.");
        lema.setFont(EstiloVisual.cuerpo(15));
        lema.setForeground(EstiloVisual.GRIS_CLARO);
        lema.setAlignmentX(Component.LEFT_ALIGNMENT);
        lema.setMaximumSize(new Dimension(Integer.MAX_VALUE, 24));
        poster.add(lema);
        poster.add(Box.createVerticalGlue());

        JPanel leyenda = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        leyenda.setOpaque(false);
        leyenda.setAlignmentX(Component.LEFT_ALIGNMENT);
        leyenda.add(crearCuadrado(EstiloVisual.BLANCO));
        leyenda.add(crearMini("Gemelo 01"));
        leyenda.add(Box.createHorizontalStrut(8));
        leyenda.add(crearCuadrado(EstiloVisual.GRIS_CLARO));
        leyenda.add(crearMini("Gemelo 02"));
        poster.add(leyenda);
        return poster;
    }

    /**
     * Crea el panel base del cartel con esquinas redondeadas sin sombra.
     *
     * @return panel del cartel sin contenido
     */
    private JPanel crearMarcoPoster() {
        JPanel poster = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                try {
                    EstiloVisual.panel(g2, 0, 0, getWidth(), getHeight(),
                            EstiloVisual.NEGRO);
                } finally {
                    g2.dispose();
                }
                super.paintComponent(g);
            }
        };
        poster.setOpaque(false);
        poster.setLayout(new BoxLayout(poster, BoxLayout.Y_AXIS));
        poster.setBorder(BorderFactory.createEmptyBorder(22, 30, 24, 30));
        poster.setPreferredSize(new Dimension(ANCHO_POSTER, ALTO_POSTER));
        poster.setMinimumSize(new Dimension(ANCHO_POSTER, ALTO_POSTER));
        return poster;
    }

    /**
     * Carga el logo de la UAM desde {@code resources}.
     *
     * <p>Si la imagen no existe, se muestra un chip con las siglas para no
     * dejar el hueco vacio.</p>
     *
     * @return etiqueta con el logo o chip de respaldo
     */
    private JComponent crearLogo() {
        Image imagen = GestorRecursos.cargarImagen(RUTA_LOGO);
        if (imagen == null) {
            return chipUam();
        }
        int anchoOriginal = imagen.getWidth(null);
        int altoOriginal = imagen.getHeight(null);
        if (anchoOriginal <= 0 || altoOriginal <= 0) {
            return chipUam();
        }
        int ancho = Math.max(1, anchoOriginal * ALTO_LOGO / altoOriginal);
        int alto = ALTO_LOGO;
        if (ancho > ANCHO_LOGO_MAXIMO) {
            ancho = ANCHO_LOGO_MAXIMO;
            alto = Math.max(1, altoOriginal * ancho / anchoOriginal);
        }
        Image escalada = imagen.getScaledInstance(ancho, alto,
                Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(escalada));
        logo.setOpaque(true);
        logo.setBackground(EstiloVisual.NEGRO);
        logo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(EstiloVisual.NEGRO, 2),
                BorderFactory.createEmptyBorder(2, 6, 2, 6)));
        logo.setToolTipText("Universidad Autónoma de Manizales");
        return logo;
    }

    /**
     * Crea el chip de respaldo cuando el logo no esta disponible.
     *
     * @return etiqueta con las siglas de la universidad
     */
    private JComponent chipUam() {
        return BarraNavegacion.chip("UAM", EstiloVisual.PAPEL, EstiloVisual.NEGRO);
    }

    /**
     * Crea un punto circular de color para la leyenda.
     *
     * @param color color del indicador
     * @return panel indicador
     */
    private JPanel crearCuadrado(Color color) {
        JPanel punto = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                try {
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(color);
                    g2.fillOval(1, 1, getWidth() - 2, getHeight() - 2);
                } finally {
                    g2.dispose();
                }
            }
        };
        punto.setOpaque(false);
        punto.setPreferredSize(new Dimension(10, 10));
        punto.setMinimumSize(new Dimension(10, 10));
        punto.setMaximumSize(new Dimension(10, 10));
        return punto;
    }

    /**
     * Crea una etiqueta pequena para la leyenda.
     *
     * @param texto contenido de la etiqueta
     * @return etiqueta configurada
     */
    private JLabel crearMini(String texto) {
        JLabel mini = new JLabel(texto);
        mini.setFont(EstiloVisual.cuerpo(12));
        mini.setForeground(EstiloVisual.GRIS_CLARO);
        return mini;
    }

    /**
     * Crea el menu de acciones.
     *
     * @return panel del menu
     */
    private JPanel crearMenu() {
        JPanel menu = new JPanel();
        menu.setOpaque(false);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setPreferredSize(new Dimension(ANCHO_MENU, ALTO_POSTER));

        menu.add(botonJugar);
        menu.add(Box.createVerticalStrut(14));
        menu.add(botonInstrucciones);
        menu.add(Box.createVerticalStrut(14));
        menu.add(botonTop3);
        menu.add(Box.createVerticalStrut(14));
        menu.add(botonSalir);
        menu.add(Box.createVerticalGlue());
        return menu;
    }

    /**
     * Registra el oyente del boton Jugar.
     *
     * @param oyente accion que se ejecuta al pulsar
     */
    public void alJugar(ActionListener oyente) {
        botonJugar.addActionListener(oyente);
    }

    /**
     * Registra el oyente del boton Instrucciones.
     *
     * @param oyente accion que se ejecuta al pulsar
     */
    public void alInstrucciones(ActionListener oyente) {
        botonInstrucciones.addActionListener(oyente);
    }

    /**
     * Registra el oyente del boton Top 3.
     *
     * @param oyente accion que se ejecuta al pulsar
     */
    public void alTop3(ActionListener oyente) {
        botonTop3.addActionListener(oyente);
    }

    /**
     * Registra el oyente del boton Salir.
     *
     * @param oyente accion que se ejecuta al pulsar
     */
    public void alSalir(ActionListener oyente) {
        botonSalir.addActionListener(oyente);
    }
}
