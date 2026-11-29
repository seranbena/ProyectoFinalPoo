package com.gemelosgravedad.vista.componente;

import javax.swing.*;
import java.awt.*;
import java.io.Serial;
import java.util.Locale;

/**
 * Boton plano de esquinas redondeadas con acento de color.
 *
 * <p>No usa sombras ni bordes gruesos: el color de fondo y un contorno fino
 * marcan la jerarquia. El tamano se fija en el constructor para que los paneles
 * con {@link javax.swing.BoxLayout} conserven la misma alineacion.</p>
 */
public final class BotonEstilo extends JButton {

    @Serial
    private static final long serialVersionUID = 1L;

    private static final int RADIO = 12;
    private static final BasicStroke TRAZO_BORDE = new BasicStroke(1f);
    private static final BasicStroke TRAZO_BORDE_ACENTO = new BasicStroke(1.5f);

    /**
     * Color de fondo del boton en estado normal.
     */
    private final Color colorBase;

    /**
     * Crea un boton con un tamano concreto.
     *
     * @param texto     etiqueta del boton
     * @param colorBase color de fondo en estado normal
     * @param ancho     ancho en pixeles
     * @param alto      alto en pixeles
     */
    public BotonEstilo(String texto, Color colorBase, int ancho, int alto) {
        super(texto == null ? "" : texto.toUpperCase(Locale.ROOT));
        this.colorBase = colorBase;
        setFont(EstiloVisual.etiqueta(16));
        setForeground(EstiloVisual.textoSobre(colorBase));
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setOpaque(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        fijarTamano(ancho, alto);
    }

    /**
     * Ajusta el tamano en los tres metodos que Swing consulta.
     *
     * @param ancho ancho en pixeles
     * @param alto  alto en pixeles
     */
    private void fijarTamano(int ancho, int alto) {
        Dimension tamano = new Dimension(ancho, alto);
        setPreferredSize(tamano);
        setMinimumSize(tamano);
        setMaximumSize(tamano);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int ancho = getWidth();
            int alto = getHeight();
            if (ancho <= 0 || alto <= 0) {
                return;
            }

            boolean pulsado = getModel().isPressed();
            boolean encima = getModel().isRollover();
            boolean activo = isEnabled();
            boolean blancoConBorde = EstiloVisual.BLANCO_BORDE.equals(colorBase);

            Color fondo = activo ? colorBase : EstiloVisual.PAPEL;
            Color texto = activo ? EstiloVisual.textoSobre(colorBase)
                    : EstiloVisual.GRIS_CLARO;
            if (activo && pulsado) {
                fondo = blancoConBorde ? EstiloVisual.BORDE
                        : EstiloVisual.oscurecer(colorBase, 0.16f);
            } else if (activo && encima) {
                fondo = blancoConBorde ? EstiloVisual.PAPEL
                        : EstiloVisual.oscurecer(colorBase, 0.07f);
            }

            g2.setColor(fondo);
            g2.fillRoundRect(0, 0, ancho, alto, RADIO, RADIO);

            Color borde;
            if (!activo) {
                borde = EstiloVisual.BORDE;
                g2.setStroke(TRAZO_BORDE);
            } else if (blancoConBorde) {
                borde = EstiloVisual.NEGRO;
                g2.setStroke(TRAZO_BORDE_ACENTO);
            } else {
                borde = EstiloVisual.esOscuro(colorBase)
                        ? EstiloVisual.oscurecer(colorBase, 0.14f)
                        : EstiloVisual.GRIS_CLARO;
                g2.setStroke(TRAZO_BORDE);
            }
            g2.setColor(borde);
            g2.drawRoundRect(0, 0, ancho - 1, alto - 1, RADIO, RADIO);

            g2.setFont(getFont());
            FontMetrics medidas = g2.getFontMetrics();
            String etiqueta = getText();
            int x = (ancho - medidas.stringWidth(etiqueta)) / 2;
            int y = (alto - medidas.getHeight()) / 2 + medidas.getAscent();
            g2.setColor(texto);
            g2.drawString(etiqueta, x, y);
        } finally {
            g2.dispose();
        }
    }
}
