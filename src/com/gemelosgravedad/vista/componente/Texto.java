package com.gemelosgravedad.vista.componente;

import javax.swing.*;
import java.awt.*;

public final class Texto extends JComponent {

    private static final long serialVersionUID = 1L;

    private static final int MARGEN_EXTRA = 4;

    private final String texto;

    private final Font fuente;

    private final Color color;

    private int alineacion = SwingConstants.CENTER;

    public Texto(String texto, Font fuente, Color color) {
        this.texto = texto;
        this.fuente = fuente;
        this.color = color;
        setFont(fuente);
        setOpaque(false);
    }

    public void setAlineacion(int alineacion) {
        this.alineacion = alineacion;
        repaint();
    }

    @Override
    public Dimension getPreferredSize() {
        FontMetrics medidas = getFontMetrics(fuente);
        return new Dimension(medidas.stringWidth(texto) + MARGEN_EXTRA,
                medidas.getHeight() + 2);
    }

    @Override
    public Dimension getMaximumSize() {
        return getPreferredSize();
    }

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
