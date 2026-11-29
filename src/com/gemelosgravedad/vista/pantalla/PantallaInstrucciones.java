package com.gemelosgravedad.vista.pantalla;

import com.gemelosgravedad.modelo.datos.TipoPowerUp;
import com.gemelosgravedad.vista.componente.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.Serial;

/**
 * Manual de operaciones: controles, objetivo, enemigos y power-ups.
 *
 * <p>Las dos columnas se construyen con las mismas piezas de estilo que el
 * resto de pantallas. Los datos variables de los power-ups se leen de
 * {@link TipoPowerUp} para no repetir duraciones en la interfaz.</p>
 */
public final class PantallaInstrucciones extends PantallaBase {

    @Serial
    private static final long serialVersionUID = 1L;

    private static final int LADO_ICONO = 12;
    private static final int TAMANO_ICONO = 8;
    private static final int ANCHO_BOTON = 240;
    private static final int ALTO_BOTON = 50;

    /**
     * Boton que vuelve al menu principal.
     */
    private final BotonEstilo botonVolver;

    /**
     * Crea el manual de operaciones y su boton de vuelta.
     */
    public PantallaInstrucciones() {
        super();
        botonVolver = new BotonEstilo("VOLVER", EstiloVisual.NEGRO,
                ANCHO_BOTON, ALTO_BOTON);
        montar("", "", "", crearCentro(), "",
                "");
    }

    /**
     * Crea el contenido central con las columnas y las acciones.
     *
     * @return contenedor central
     */
    private JPanel crearCentro() {
        JPanel principal = new JPanel(new BorderLayout());
        principal.setOpaque(false);
        principal.setBorder(BorderFactory.createEmptyBorder(20, 42, 8, 42));
        principal.add(crearColumnas(), BorderLayout.CENTER);
        principal.add(BarraNavegacion.acciones(botonVolver),
                BorderLayout.SOUTH);
        return principal;
    }

    /**
     * Crea las dos columnas del manual.
     *
     * @return panel con las columnas
     */
    private JPanel crearColumnas() {
        JPanel columnas = new JPanel(new GridLayout(1, 2, 26, 0));
        columnas.setOpaque(false);

        PanelTarjeta izquierda = new PanelTarjeta(EstiloVisual.BLANCO,
                EstiloVisual.ROJO);
        izquierda.setLayout(new BoxLayout(izquierda, BoxLayout.Y_AXIS));
        izquierda.setBorder(BorderFactory.createEmptyBorder(16, 22, 16, 22));

        seccion(izquierda, "01 // CONTROLES", EstiloVisual.AMARILLO);
        linea(izquierda, "1 JUGADOR: ←/→ O A/D + ESPACIO.", EstiloVisual.NEGRO, false);
        linea(izquierda, "2 JUGADORES: P1 A/D + W // P2 ←/→ + ↑.", EstiloVisual.NEGRO, false);
        linea(izquierda, "P   PAUSA        ESC   MENÚ", EstiloVisual.NEGRO, false);

        seccion(izquierda, "02 // MANDO XBOX/PLAY", EstiloVisual.AMARILLO);
        linea(izquierda, "CONFIGURA STEAM O DS4WINDOWS PARA ENVIAR TECLAS.",
                EstiloVisual.NEGRO, false);
        linea(izquierda, "DOS MANDOS: UN PERFIL POR CONTROL.", EstiloVisual.NEGRO, false);

        seccion(izquierda, "03 // OBJETIVO", EstiloVisual.AMARILLO);
        linea(izquierda, "EL TIEMPO SUMA 2 PUNTOS POR SEGUNDO.", EstiloVisual.NEGRO, false);
        linea(izquierda, "CADA 10 SEGUNDOS SUBE LA DIFICULTAD.", EstiloVisual.NEGRO, false);

        seccion(izquierda, "04 // CRISTALES", EstiloVisual.AMARILLO);
        linea(izquierda, "CADA CRISTAL VALE 25 PUNTOS.", EstiloVisual.NEGRO, false);
        linea(izquierda, "APARECEN EN EL PISO O EN EL TECHO.", EstiloVisual.NEGRO, false);

        seccion(izquierda, "05 // HUECOS, PLATAFORMAS Y SOGA",
                EstiloVisual.AMARILLO);
        linea(izquierda, "PISO Y TECHO ROTOS: SALTA ENTRE PLATAFORMAS.",
                EstiloVisual.NEGRO, false);
        linea(izquierda, "SI CAE UNO, LA SOGA LO DEJA COLGANDO.", EstiloVisual.ROJO, true);
        linea(izquierda, "EN 1P: ESPACIO RESCATA AL COLGADO.", EstiloVisual.ROJO, true);
        linea(izquierda, "EN 2P: EL COMPAÑERO SALTA PARA RESCATAR.",
                EstiloVisual.ROJO, true);
        izquierda.add(Box.createVerticalGlue());
        columnas.add(izquierda);

        PanelTarjeta derecha = new PanelTarjeta(EstiloVisual.BLANCO,
                EstiloVisual.AZUL);
        derecha.setLayout(new BoxLayout(derecha, BoxLayout.Y_AXIS));
        derecha.setBorder(BorderFactory.createEmptyBorder(16, 22, 16, 22));

        seccion(derecha, "06 // ENEMIGOS", EstiloVisual.AMARILLO);
        filaEnemigo(derecha, EstiloVisual.ROJO, "CAMINANTE", "AVANZA POR EL PISO.");
        filaEnemigo(derecha, EstiloVisual.MORADO, "MURCIÉLAGO", "AVANZA POR EL TECHO.");
        filaEnemigo(derecha, EstiloVisual.VERDE, "DRON", "VUELA POR EL CENTRO.");
        linea(derecha, "SI TE TOCAN, PIERDES UNA VIDA.", EstiloVisual.ROJO, true);

        seccion(derecha, "07 // POWER-UPS", EstiloVisual.AMARILLO);
        filaEnemigo(derecha, TipoPowerUp.ESCUDO.getColor(), "ESCUDO [E]",
                TipoPowerUp.ESCUDO.getDuracionSegundos() + " S. RESISTE UN GOLPE.");
        filaEnemigo(derecha, TipoPowerUp.TURBO.getColor(), "TURBO [T]",
                TipoPowerUp.TURBO.getDuracionSegundos() + " S. DESTRUYE ENEMIGOS.");
        filaEnemigo(derecha, EstiloVisual.MORADO, "ORBE", "INTERCAMBIA LOS GEMELOS.");
        linea(derecha, "EL TURBO TAMBIÉN TE HACE MÁS GRANDE.",
                EstiloVisual.NEGRO, false);

        seccion(derecha, "08 // VIDAS Y EXTRA", EstiloVisual.AMARILLO);
        linea(derecha, "EMPIEZAS CON 3 VIDAS.", EstiloVisual.NEGRO, false);
        linea(derecha, "TRAS UN GOLPE: 2 S INVULNERABLE.", EstiloVisual.NEGRO, false);
        linea(derecha, "ENEMIGO DESTRUIDO CON TURBO: +50.", EstiloVisual.NEGRO, false);
        derecha.add(Box.createVerticalGlue());
        columnas.add(derecha);
        return columnas;
    }

    /**
     * Agrega una cabecera de seccion a una tarjeta.
     *
     * @param tarjeta tarjeta que recibe la seccion
     * @param titulo  texto de la seccion
     * @param acento  color del texto
     */
    private static void seccion(JPanel tarjeta, String titulo, Color acento) {
        if (tarjeta.getComponentCount() > 0) {
            tarjeta.add(Box.createVerticalStrut(9));
        }
        JLabel cabecera = new JLabel(titulo);
        cabecera.setOpaque(true);
        cabecera.setBackground(EstiloVisual.NEGRO);
        cabecera.setForeground(acento);
        cabecera.setFont(EstiloVisual.titulo(12));
        cabecera.setBorder(BorderFactory.createEmptyBorder(4, 9, 4, 9));
        cabecera.setAlignmentX(Component.LEFT_ALIGNMENT);
        cabecera.setMaximumSize(new Dimension(Integer.MAX_VALUE, 26));
        tarjeta.add(cabecera);
        tarjeta.add(Box.createVerticalStrut(5));
    }

    /**
     * Agrega una linea de texto a una tarjeta.
     *
     * @param tarjeta tarjeta que recibe la linea
     * @param texto   contenido
     * @param color   color del texto
     * @param fuerte  {@code true} para usar negrita monoespaciada
     */
    private static void linea(JPanel tarjeta, String texto, Color color,
                              boolean fuerte) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(fuerte ? EstiloVisual.mono(12)
                : EstiloVisual.monoNormal(12));
        etiqueta.setForeground(color);
        etiqueta.setBorder(BorderFactory.createEmptyBorder(1, 8, 1, 0));
        etiqueta.setAlignmentX(Component.LEFT_ALIGNMENT);
        etiqueta.setMaximumSize(new Dimension(Integer.MAX_VALUE, 21));
        tarjeta.add(etiqueta);
    }

    /**
     * Agrega una fila con icono de color a una tarjeta.
     *
     * @param tarjeta tarjeta que recibe la fila
     * @param color   color del icono
     * @param nombre  nombre del elemento
     * @param detalle descripcion breve
     */
    private static void filaEnemigo(JPanel tarjeta, Color color, String nombre,
                                    String detalle) {
        JLabel fila = new JLabel(nombre + "  /  " + detalle);
        fila.setIcon(crearIcono(color));
        fila.setIconTextGap(8);
        fila.setFont(EstiloVisual.monoNormal(12));
        fila.setForeground(EstiloVisual.NEGRO);
        fila.setAlignmentX(Component.LEFT_ALIGNMENT);
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        tarjeta.add(fila);
    }

    /**
     * Crea un icono cuadrado redondeado de color con borde sutil.
     *
     * @param color color del cuadrado
     * @return icono generado
     */
    private static ImageIcon crearIcono(Color color) {
        BufferedImage imagen = new BufferedImage(LADO_ICONO, LADO_ICONO,
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = imagen.createGraphics();
        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(color);
            g.fillRoundRect(1, 1, LADO_ICONO - 2, LADO_ICONO - 2, 6, 6);
            g.setColor(EstiloVisual.conAlfa(EstiloVisual.NEGRO, 50));
            g.drawRoundRect(1, 1, LADO_ICONO - 3, LADO_ICONO - 3, 6, 6);
        } finally {
            g.dispose();
        }
        return new ImageIcon(imagen);
    }

    /**
     * Registra el oyente del boton Volver.
     *
     * @param oyente accion que se ejecuta al pulsar
     */
    public void alVolver(ActionListener oyente) {
        botonVolver.addActionListener(oyente);
    }
}
