package com.gemelosgravedad.vista.componente;

import com.gemelosgravedad.recursos.GestorRecursos;

import javax.swing.*;
import java.awt.*;

public class PanelFondo extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final Color REJILLA = new Color(228, 228, 228);
    private static final Color REJILLA_FUERTE = new Color(210, 210, 210);
    private static final Color CRUZ = new Color(175, 175, 175);
    private static final int PASO_REJILLA = 40;
    private static final int PASO_REJILLA_FUERTE = 200;
    private static final BasicStroke TRAZO_FINO = new BasicStroke(1f);
    private static final BasicStroke TRAZO_MEDIO = new BasicStroke(1.2f);

    private final transient Image imagenFondo;

    public PanelFondo(String rutaImagen) {
        imagenFondo = rutaImagen == null
                ? null
                : GestorRecursos.cargarImagen(rutaImagen);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_OFF);

            int ancho = getWidth();
            int alto = getHeight();

            if (imagenFondo != null) {
                dibujarImagenCubriendo(g2, ancho, alto);
            } else {
                dibujarPapel(g2, ancho, alto);
            }
        } finally {
            g2.dispose();
        }
    }

    private void dibujarImagenCubriendo(Graphics2D g2, int ancho, int alto) {
        int anchoImagen = imagenFondo.getWidth(null);
        int altoImagen = imagenFondo.getHeight(null);
        if (anchoImagen <= 0 || altoImagen <= 0) {
            dibujarPapel(g2, ancho, alto);
            return;
        }
        double escala = Math.max((double) ancho / anchoImagen,
                (double) alto / altoImagen);
        int anchoDibujo = (int) Math.ceil(anchoImagen * escala);
        int altoDibujo = (int) Math.ceil(altoImagen * escala);
        int x = (ancho - anchoDibujo) / 2;
        int y = (alto - altoDibujo) / 2;
        g2.drawImage(imagenFondo, x, y, anchoDibujo, altoDibujo, null);
    }

    private void dibujarPapel(Graphics2D g2, int ancho, int alto) {
        g2.setColor(EstiloVisual.PAPEL);
        g2.fillRect(0, 0, ancho, alto);

        g2.setColor(REJILLA);
        g2.setStroke(TRAZO_FINO);
        for (int x = 0; x < ancho; x += PASO_REJILLA) {
            g2.drawLine(x, 0, x, alto);
        }
        for (int y = 0; y < alto; y += PASO_REJILLA) {
            g2.drawLine(0, y, ancho, y);
        }

        g2.setColor(REJILLA_FUERTE);
        g2.setStroke(TRAZO_MEDIO);
        for (int x = 0; x < ancho; x += PASO_REJILLA_FUERTE) {
            g2.drawLine(x, 0, x, alto);
        }
        for (int y = 0; y < alto; y += PASO_REJILLA_FUERTE) {
            g2.drawLine(0, y, ancho, y);
        }

        for (int x = PASO_REJILLA_FUERTE; x < ancho; x += PASO_REJILLA_FUERTE) {
            for (int y = PASO_REJILLA_FUERTE; y < alto; y += PASO_REJILLA_FUERTE) {
                EstiloVisual.cruz(g2, x, y, 11, CRUZ);
            }
        }
    }
}
