package com.gemelosgravedad.recursos;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public final class GestorRecursos {

    private GestorRecursos() {
    }

    public static Image cargarImagen(String ruta) {
        URL url = LocalizadorRecursos.localizar(ruta);
        if (url == null) {
            return null;
        }
        try {
            return ImageIO.read(url);
        } catch (IOException e) {
            System.err.println("No se pudo cargar la imagen: " + ruta);
            return null;
        }
    }

    public static Image[] cargarCuadros(String prefijo, int cantidad) {
        Image[] cuadros = new Image[cantidad];
        for (int i = 0; i < cantidad; i++) {
            cuadros[i] = cargarImagen(prefijo + "_" + (i + 1) + ".png");
        }
        return cuadros;
    }

    public static Image[] tintarCuadros(Image[] originales, Color color, float alfa) {
        if (originales == null) {
            return null;
        }
        Image[] tintados = new Image[originales.length];
        for (int i = 0; i < originales.length; i++) {
            Image original = originales[i];
            if (original == null) {
                continue;
            }
            int ancho = original.getWidth(null);
            int alto = original.getHeight(null);
            if (ancho <= 0 || alto <= 0) {
                continue;
            }
            BufferedImage copia = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = copia.createGraphics();
            try {
                g.drawImage(original, 0, 0, null);
                g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_ATOP, alfa));
                g.setColor(color);
                g.fillRect(0, 0, ancho, alto);
            } finally {
                g.dispose();
            }
            tintados[i] = copia;
        }
        return tintados;
    }
}
