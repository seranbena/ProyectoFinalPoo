package com.gemelosgravedad.vista.componente;

import java.awt.*;

public final class EstiloVisual {

    private static final BasicStroke TRAZO_PANEL = new BasicStroke(1.2f);
    private static final BasicStroke TRAZO_BORDE_JUEGO = new BasicStroke(1.5f);

    public static final Color NEGRO = new Color(18, 18, 18);

    public static final Color CARBON = new Color(12, 12, 12);

    public static final Color CARBON_CLARO = new Color(36, 36, 36);

    public static final Color PAPEL = new Color(245, 245, 245);

    public static final Color BLANCO = new Color(255, 255, 255);

    public static final Color BLANCO_BORDE = new Color(252, 252, 252);

    public static final Color ROJO = new Color(225, 100, 100);

    public static final Color AZUL = new Color(91, 124, 250);

    public static final Color AMARILLO = new Color(242, 201, 76);

    public static final Color VERDE = new Color(91, 191, 163);

    public static final Color MORADO = new Color(167, 139, 219);

    public static final Color GRIS = new Color(115, 115, 115);

    public static final Color GRIS_CLARO = new Color(165, 165, 165);

    public static final Color BORDE = new Color(224, 224, 224);

    private static final String FUENTE_TITULO = "Segoe UI";
    private static final String FUENTE_CUERPO = "Segoe UI";
    private static final String FUENTE_MONO = "Consolas";
    private static final int RADIO_PANEL = 18;

    private EstiloVisual() {
    }

    public static Font titulo(int tamano) {
        return new Font(FUENTE_TITULO, Font.BOLD, tamano);
    }

    public static Font etiqueta(int tamano) {
        return new Font(FUENTE_TITULO, Font.BOLD, tamano);
    }

    public static Font cuerpo(int tamano) {
        return new Font(FUENTE_CUERPO, Font.PLAIN, tamano);
    }

    public static Font mono(int tamano) {
        return new Font(FUENTE_MONO, Font.BOLD, tamano);
    }

    public static Font monoNormal(int tamano) {
        return new Font(FUENTE_MONO, Font.PLAIN, tamano);
    }

    public static void panel(Graphics2D g, int x, int y, int ancho, int alto,
                             Color fondo) {
        Object anterior = g.getRenderingHint(RenderingHints.KEY_ANTIALIASING);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        boolean conBordeOscuro = BLANCO_BORDE.equals(fondo);
        g.setColor(fondo);
        g.fillRoundRect(x, y, ancho, alto, RADIO_PANEL, RADIO_PANEL);
        if (conBordeOscuro) {
            g.setColor(NEGRO);
            g.setStroke(TRAZO_BORDE_JUEGO);
        } else {
            g.setColor(esOscuro(fondo) ? new Color(255, 255, 255, 36) : BORDE);
            g.setStroke(TRAZO_PANEL);
        }
        g.drawRoundRect(x, y, ancho - 1, alto - 1, RADIO_PANEL, RADIO_PANEL);

        if (anterior != null) {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, anterior);
        }
    }

    public static void franjas(Graphics2D g, int x, int y, int ancho, int alto,
                               Color color) {
        g.setColor(CARBON);
        g.fillRect(x, y, ancho, alto);
        g.setColor(conAlfa(color, 150));
        g.fillRect(x, y, ancho, Math.max(1, Math.min(2, alto)));
    }

    public static void cruz(Graphics2D g, int x, int y, int tam, Color color) {
        g.setColor(color);
        g.fillRect(x - tam / 2, y, tam, 1);
        g.fillRect(x, y - tam / 2, 1, tam);
    }

    public static Color textoSobre(Color fondo) {
        return brillo(fondo) > 150 ? NEGRO : BLANCO;
    }

    public static boolean esOscuro(Color color) {
        return brillo(color) < 110;
    }

    public static Color oscurecer(Color color, float cantidad) {
        return mezclar(color, NEGRO, cantidad);
    }

    public static Color mezclar(Color base, Color mezcla, float cantidad) {
        float factor = Math.max(0f, Math.min(1f, cantidad));
        return new Color(
                Math.round(base.getRed() + (mezcla.getRed() - base.getRed()) * factor),
                Math.round(base.getGreen() + (mezcla.getGreen() - base.getGreen()) * factor),
                Math.round(base.getBlue() + (mezcla.getBlue() - base.getBlue()) * factor),
                base.getAlpha());
    }

    public static Color conAlfa(Color color, int alfa) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(),
                Math.max(0, Math.min(255, alfa)));
    }

    private static int brillo(Color color) {
        return (color.getRed() * 299 + color.getGreen() * 587
                + color.getBlue() * 114) / 1000;
    }
}
