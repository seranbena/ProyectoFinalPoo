package com.gemelosgravedad.vista.componente;

import javax.swing.*;
import java.awt.*;


public final class PanelTarjeta extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final int BARRA_ACENTO = 3;
    private static final int MARGEN_ACENTO = 12;

    
    private final Color colorFondo;

    
    private final Color colorAcento;

    
    public PanelTarjeta(Color colorFondo, Color colorAcento) {
        this.colorFondo = colorFondo;
        this.colorAcento = colorAcento;
        setOpaque(false);
    }

    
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
