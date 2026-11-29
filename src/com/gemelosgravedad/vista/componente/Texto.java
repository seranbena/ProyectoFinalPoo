package com.gemelosgravedad.vista.componente;

import javax.swing.*;
import java.awt.*;
import java.io.Serial;

/**
 * Texto decorativo con alineacion configurable.
 *
 * <p>Se usa en los carteles de las pantallas de menu alli donde un
 * {@link javax.swing.JLabel} no permite ajustar la medicion del bloque.</p>
 */
public final class Texto extends JComponent {

    @Serial
    private static final long serialVersionUID = 1L;

    private static final int MARGEN_EXTRA = 4;

    /**
     * Contenido del texto.
     */
    private final String texto;

    /**
     * Fuente usada para medir y dibujar.
     */
    private final Font fuente;

    /**
     * Color principal del texto.
     */
    private final Color color;

    /**
     * Alineacion horizontal del texto.
     */
    private int alineacion = SwingConstants.CENTER;

    /**
     * Crea un texto decorativo.
     *
     * @param texto  contenido inicial
     * @param fuente fuente del texto
     * @param color  color principal
     */
    public Texto(String texto, Font fuente, Color color) {
        this.texto = texto;
        this.fuente = fuente;
        this.color = color;
        setFont(fuente);
        setOpaque(false);
    }

    /**
     * Cambia la alineacion horizontal del texto.
     *
     * @param alineacion una de las constantes de {@link SwingConstants}
     */
    public void setAlineacion(int alineacion) {
        this.alineacion = alineacion;
        repaint();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Dimension getPreferredSize() {
        FontMetrics medidas = getFontMetrics(fuente);
        return new Dimension(medidas.stringWidth(texto) + MARGEN_EXTRA,
                medidas.getHeight() + 2);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Dimension getMaximumSize() {
        return getPreferredSize();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setFont(fuente);
            FontMetrics medidas = g2.getFontMetrics();
            int ancho = medidas.stringWidth(texto);
            int x;
            if (alineacion == SwingConstants.LEFT) {
                x = 0;
            } else if (alineacion == SwingConstants.RIGHT) {
                x = getWidth() - ancho;
            } else {
                x = (getWidth() - ancho) / 2;
            }
            int y = (getHeight() - medidas.getHeight()) / 2 + medidas.getAscent();
            if (texto != null && !texto.isEmpty()) {
                g2.setColor(color);
                g2.drawString(texto, x, y);
            }
        } finally {
            g2.dispose();
        }
    }
}
