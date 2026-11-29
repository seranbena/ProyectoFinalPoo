package com.gemelosgravedad.vista.componente;

import javax.swing.*;
import java.awt.*;
import java.io.Serial;

/**
 * Tarjeta minimalista de esquinas redondeadas, sombra suave y acento lateral.
 *
 * <p>Es el contenedor comun de formularios, tablas y carteles. La tarjeta no
 * pinta su contenido: las pantallas le agregan componentes con un
 * {@link javax.swing.BoxLayout} o un {@link java.awt.BorderLayout}.</p>
 */
public final class PanelTarjeta extends JPanel {

    @Serial
    private static final long serialVersionUID = 1L;

    private static final int BARRA_ACENTO = 3;
    private static final int MARGEN_ACENTO = 12;

    /**
     * Color de relleno de la tarjeta.
     */
    private final Color colorFondo;

    /**
     * Color de la barra de acento lateral.
     */
    private final Color colorAcento;

    /**
     * Crea una tarjeta con los colores indicados.
     *
     * @param colorFondo  color de relleno
     * @param colorAcento color de la barra lateral
     */
    public PanelTarjeta(Color colorFondo, Color colorAcento) {
        this.colorFondo = colorFondo;
        this.colorAcento = colorAcento;
        setOpaque(false);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int ancho = getWidth();
            int alto = getHeight();
            if (ancho <= 12 || alto <= 12) {
                return;
            }

            EstiloVisual.panel(g2, 0, 0, ancho, alto, colorFondo);

            if (colorAcento != null) {
                g2.setColor(colorAcento);
                g2.fillRoundRect(MARGEN_ACENTO, MARGEN_ACENTO,
                        BARRA_ACENTO, Math.max(4, alto - MARGEN_ACENTO * 2),
                        BARRA_ACENTO, BARRA_ACENTO);
            }
        } finally {
            g2.dispose();
        }
    }
}
