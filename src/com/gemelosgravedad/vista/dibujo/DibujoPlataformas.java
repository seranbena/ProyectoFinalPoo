package com.gemelosgravedad.vista.dibujo;

import com.gemelosgravedad.modelo.datos.Plataforma;
import com.gemelosgravedad.modelo.juego.EstadoJuego;
import com.gemelosgravedad.vista.componente.EstiloVisual;

import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class DibujoPlataformas {

    private static final Color CUERPO_SUELO = new Color(33, 33, 33);
    private static final Color CUERPO_TECHO = new Color(48, 45, 38);
    private static final Color CUERPO_PLATAFORMA = new Color(62, 59, 52);
    private static final Color HUELLA = new Color(46, 44, 40);
    private static final Color JUNTA = new Color(24, 24, 24);
    private static final Color POZO = new Color(5, 5, 5);
    private static final Color ROJO_OSCURO = new Color(92, 18, 14);
    private static final Color BISEL = new Color(70, 66, 56);
    private static final int ALTO_HUECO_TECHO = 18;
    private static final int ANCHO_BORDE_POZO = 4;
    private static final int ANCHO_AVISO = 15;
    private static final int ALTO_AVISO_PISO = 10;
    private static final int ALTO_AVISO_TECHO = 8;
    private static final int ANCHO_SENAL = 78;
    private static final int ALTO_SENAL = 20;
    private static final int RAYOS_POR_HUECO = 3;
    private static final BasicStroke TRAZO_GRUESO = new BasicStroke(3f);
    private static final BasicStroke TRAZO_MEDIO = new BasicStroke(2.5f);
    private static final BasicStroke TRAZO_FINO = new BasicStroke(2f);

    private DibujoPlataformas() {
    }

    public static void dibujar(Graphics2D g, List<Plataforma> plataformas, int tick) {
        if (plataformas == null || plataformas.isEmpty()) {
            return;
        }
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_OFF);

        List<Hueco> huecosPiso = buscarHuecos(plataformas, Plataforma.Tipo.SUELO);
        List<Hueco> huecosTecho = buscarHuecos(plataformas, Plataforma.Tipo.TECHO);

        for (Hueco hueco : huecosPiso) {
            dibujarHuecoPiso(g, hueco, tick);
        }
        for (Hueco hueco : huecosTecho) {
            dibujarHuecoTecho(g, hueco, tick);
        }

        for (Plataforma plataforma : plataformas) {
            switch (plataforma.getTipo()) {
                case SUELO:
                    dibujarSuelo(g, plataforma);
                    break;
                case TECHO:
                    dibujarTecho(g, plataforma);
                    break;
                case FLOTANTE:
                    dibujarFlotante(g, plataforma);
                    break;
            }
        }

        for (Hueco hueco : huecosPiso) {
            dibujarAvisoPiso(g, hueco, tick);
        }
        for (Hueco hueco : huecosTecho) {
            dibujarAvisoTecho(g, hueco, tick);
        }
    }

    private static List<Hueco> buscarHuecos(List<Plataforma> plataformas,
                                            Plataforma.Tipo tipo) {
        List<Plataforma> tramos = new ArrayList<>();
        for (Plataforma plataforma : plataformas) {
            if (plataforma.getTipo() == tipo) {
                tramos.add(plataforma);
            }
        }
        tramos.sort(Comparator.comparingInt(Plataforma::getX));

        List<Hueco> huecos = new ArrayList<>();
        for (int i = 0; i < tramos.size() - 1; i++) {
            Plataforma actual = tramos.get(i);
            Plataforma siguiente = tramos.get(i + 1);
            int inicio = actual.getX() + actual.getAncho();
            int ancho = siguiente.getX() - inicio;
            if (ancho > 0) {
                huecos.add(new Hueco(inicio, ancho));
            }
        }
        return huecos;
    }

    private static void dibujarHuecoPiso(Graphics2D g, Hueco hueco, int tick) {
        int inicio = hueco.getInicio();
        int ancho = hueco.getAncho();
        int alto = EstadoJuego.ALTO - EstadoJuego.PISO;
        int centro = hueco.getCentro();

        dibujarPozo(g, inicio, ancho, EstadoJuego.PISO, alto);
        g.setColor(EstiloVisual.NEGRO);
        g.fillRect(inicio + ANCHO_BORDE_POZO, EstadoJuego.PISO, 2, alto);
        g.fillRect(inicio + ancho - ANCHO_BORDE_POZO - 2, EstadoJuego.PISO, 2, alto);

        EstiloVisual.franjas(g, inicio, EstadoJuego.PISO, ancho, ALTO_AVISO_PISO,
                EstiloVisual.ROJO);
        EstiloVisual.franjas(g, inicio, EstadoJuego.ALTO - 9, ancho, 9,
                EstiloVisual.AMARILLO);

        Shape recorte = g.getClip();
        try {
            g.clipRect(inicio + 6, EstadoJuego.PISO + 11, ancho - 12, alto - 21);
            g.setStroke(TRAZO_GRUESO);
            for (int k = 0; k < RAYOS_POR_HUECO; k++) {
                int y = EstadoJuego.PISO + 14 + ((tick * 2 + k * 13) % 28);
                g.setColor(k % 2 == 0 ? EstiloVisual.ROJO : EstiloVisual.AMARILLO);
                g.drawLine(centro - 13, y, centro, y + 11);
                g.drawLine(centro + 13, y, centro, y + 11);
            }
        } finally {
            g.setClip(recorte);
        }
    }

    private static void dibujarHuecoTecho(Graphics2D g, Hueco hueco, int tick) {
        int inicio = hueco.getInicio();
        int ancho = hueco.getAncho();
        int arriba = EstadoJuego.TECHO - ALTO_HUECO_TECHO;
        int centro = hueco.getCentro();

        dibujarPozo(g, inicio, ancho, arriba, ALTO_HUECO_TECHO);
        EstiloVisual.franjas(g, inicio, EstadoJuego.TECHO - 7, ancho, 7,
                EstiloVisual.ROJO);

        Shape recorte = g.getClip();
        try {
            g.clipRect(inicio + 5, arriba + 2, ancho - 10, ALTO_HUECO_TECHO - 4);
            g.setStroke(TRAZO_MEDIO);
            for (int k = 0; k < RAYOS_POR_HUECO; k++) {
                int y = arriba + 3 + ((tick * 2 + k * 7) % 17);
                g.setColor(k % 2 == 0 ? EstiloVisual.ROJO : EstiloVisual.AMARILLO);
                g.drawLine(centro - 10, y + 6, centro, y);
                g.drawLine(centro + 10, y + 6, centro, y);
            }
        } finally {
            g.setClip(recorte);
        }
    }

    private static void dibujarPozo(Graphics2D g, int inicio, int ancho,
                                    int y, int alto) {
        g.setColor(POZO);
        g.fillRect(inicio, y, ancho, alto);
        g.setColor(ROJO_OSCURO);
        g.fillRect(inicio, y, ANCHO_BORDE_POZO, alto);
        g.fillRect(inicio + ancho - ANCHO_BORDE_POZO, y, ANCHO_BORDE_POZO, alto);
    }

    private static void dibujarAvisoPiso(Graphics2D g, Hueco hueco, int tick) {
        int inicio = hueco.getInicio();
        int ancho = hueco.getAncho();
        EstiloVisual.franjas(g, inicio - ANCHO_AVISO, EstadoJuego.PISO - 4,
                ANCHO_AVISO, ALTO_AVISO_PISO, EstiloVisual.ROJO);
        EstiloVisual.franjas(g, inicio + ancho, EstadoJuego.PISO - 4,
                ANCHO_AVISO, ALTO_AVISO_PISO, EstiloVisual.ROJO);
        dibujarSenal(g, hueco.getCentro(), EstadoJuego.PISO - 32, tick, true);
    }

    private static void dibujarAvisoTecho(Graphics2D g, Hueco hueco, int tick) {
        int inicio = hueco.getInicio();
        int ancho = hueco.getAncho();
        EstiloVisual.franjas(g, inicio - ANCHO_AVISO, EstadoJuego.TECHO - 6,
                ANCHO_AVISO, ALTO_AVISO_TECHO, EstiloVisual.AMARILLO);
        EstiloVisual.franjas(g, inicio + ancho, EstadoJuego.TECHO - 6,
                ANCHO_AVISO, ALTO_AVISO_TECHO, EstiloVisual.AMARILLO);
        dibujarSenal(g, hueco.getCentro(), EstadoJuego.TECHO + 9, tick, false);
    }

    private static void dibujarSenal(Graphics2D g, int centroX, int y, int tick,
                                     boolean apuntaAbajo) {
        int x = centroX - ANCHO_SENAL / 2;

        g.setColor(EstiloVisual.NEGRO);
        g.fillRect(x + 4, y + 4, ANCHO_SENAL, ALTO_SENAL);
        g.setColor(EstiloVisual.AMARILLO);
        g.fillRect(x, y, ANCHO_SENAL, ALTO_SENAL);
        g.setColor(EstiloVisual.NEGRO);
        g.setStroke(TRAZO_FINO);
        g.drawRect(x, y, ANCHO_SENAL, ALTO_SENAL);

        boolean pulso = (tick / 14) % 2 == 0;
        g.setColor(pulso ? EstiloVisual.ROJO : EstiloVisual.NEGRO);
        g.fillRect(x + 4, y + 4, 13, ALTO_SENAL - 8);
        g.setFont(EstiloVisual.mono(11));
        g.setColor(EstiloVisual.PAPEL);
        g.drawString("!", x + 9, y + ALTO_SENAL - 6);

        g.setFont(EstiloVisual.mono(9));
        g.setColor(EstiloVisual.NEGRO);
        g.drawString("VACIO", x + 22, y + ALTO_SENAL - 6);

        Polygon flecha = new Polygon();
        if (apuntaAbajo) {
            flecha.addPoint(centroX - 8, y + ALTO_SENAL + 1);
            flecha.addPoint(centroX + 8, y + ALTO_SENAL + 1);
            flecha.addPoint(centroX, y + ALTO_SENAL + 8);
        } else {
            flecha.addPoint(centroX - 8, y - 1);
            flecha.addPoint(centroX + 8, y - 1);
            flecha.addPoint(centroX, y - 8);
        }
        g.setColor(EstiloVisual.NEGRO);
        g.fillPolygon(flecha);
        g.setColor(EstiloVisual.ROJO);
        flecha.translate(0, apuntaAbajo ? -2 : 2);
        g.fillPolygon(flecha);
    }

    private static void dibujarSuelo(Graphics2D g, Plataforma plataforma) {
        int x = plataforma.getX();
        int y = plataforma.getY();
        int ancho = plataforma.getAncho();
        int alto = EstadoJuego.ALTO - y;

        g.setColor(CUERPO_SUELO);
        g.fillRect(x, y, ancho, alto);

        g.setColor(JUNTA);
        g.setStroke(TRAZO_FINO);
        for (int linea = x + 26; linea < x + ancho; linea += 30) {
            g.drawLine(linea, y + 10, linea, EstadoJuego.ALTO);
        }

        for (int bloque = 0; bloque < ancho; bloque += 24) {
            g.setColor((bloque / 24) % 2 == 0 ? EstiloVisual.CARBON_CLARO : EstiloVisual.NEGRO);
            g.fillRect(x + bloque, y, Math.min(24, ancho - bloque), 6);
        }
        g.setColor(EstiloVisual.NEGRO);
        g.fillRect(x, y - 3, ancho, 3);
        g.fillRect(x, y + 6, ancho, 2);
        g.fillRect(x, y, 5, alto);
        g.fillRect(x + ancho - 5, y, 5, alto);

        g.setColor(EstiloVisual.AMARILLO);
        g.fillRect(x + 12, y + 20, 12, 12);
        g.fillRect(x + ancho - 24, y + 20, 12, 12);
        g.setColor(EstiloVisual.NEGRO);
        g.fillRect(x + 16, y + 24, 4, 4);
        g.fillRect(x + ancho - 20, y + 24, 4, 4);
    }

    private static void dibujarTecho(Graphics2D g, Plataforma plataforma) {
        int x = plataforma.getX();
        int y = plataforma.getY();
        int ancho = plataforma.getAncho();
        int alto = plataforma.getAlto();

        g.setColor(EstiloVisual.NEGRO);
        g.fillRect(x + 5, y + 5, ancho, alto);
        g.setColor(CUERPO_TECHO);
        g.fillRect(x, y, ancho, alto);
        g.setColor(BISEL);
        g.fillRect(x, y, ancho, 3);
        g.setColor(EstiloVisual.NEGRO);
        g.fillRect(x, y + alto - 3, ancho, 3);
        g.fillRect(x, y, 4, alto);
        g.fillRect(x + ancho - 4, y, 4, alto);

        for (int remache = x + 18; remache < x + ancho - 12; remache += 42) {
            g.setColor(EstiloVisual.NEGRO);
            g.fillRect(remache, y + 7, 6, 6);
            g.setColor(EstiloVisual.PAPEL);
            g.fillRect(remache + 2, y + 9, 2, 2);
        }

        EstiloVisual.franjas(g, x, y + alto - 7, ancho, 7, EstiloVisual.AMARILLO);
    }

    private static void dibujarFlotante(Graphics2D g, Plataforma plataforma) {
        int x = plataforma.getX();
        int y = plataforma.getY();
        int ancho = plataforma.getAncho();
        int alto = plataforma.getAlto();

        g.setColor(EstiloVisual.NEGRO);
        g.fillRect(x + 7, y + 7, ancho, alto);
        g.setColor(CUERPO_PLATAFORMA);
        g.fillRect(x, y, ancho, alto);

        Shape recorte = g.getClip();
        try {
            g.clipRect(x + 4, y + 4, ancho - 8, alto - 8);
            g.setColor(HUELLA);
            g.setStroke(TRAZO_FINO);
            for (int linea = x - alto; linea < x + ancho; linea += 18) {
                g.drawLine(linea, y + alto, linea + alto, y);
            }
        } finally {
            g.setClip(recorte);
        }

        g.setColor(EstiloVisual.NEGRO);
        g.fillRect(x, y, ancho, 4);
        g.fillRect(x, y + alto - 4, ancho, 4);
        g.fillRect(x, y, 4, alto);
        g.fillRect(x + ancho - 4, y, 4, alto);

        g.setColor(EstiloVisual.CARBON_CLARO);
        g.fillRect(x + 4, y + 4, ancho - 8, 4);
        g.setColor(EstiloVisual.GRIS);
        g.fillRect(x + 4, y + alto - 8, ancho - 8, 4);
        g.setColor(EstiloVisual.NEGRO);
        g.fillRect(x + 4, y + 8, ancho - 8, 2);
        g.fillRect(x + 4, y + alto - 10, ancho - 8, 2);

        g.fillRect(x + 8, y + 12, 6, 6);
        g.fillRect(x + ancho - 14, y + 12, 6, 6);
        g.fillRect(x + 8, y + alto - 18, 6, 6);
        g.fillRect(x + ancho - 14, y + alto - 18, 6, 6);
        g.setColor(EstiloVisual.PAPEL);
        g.fillRect(x + 10, y + 14, 2, 2);
        g.fillRect(x + ancho - 12, y + 14, 2, 2);
        g.fillRect(x + 10, y + alto - 16, 2, 2);
        g.fillRect(x + ancho - 12, y + alto - 16, 2, 2);
    }

    private static final class Hueco {

        private final int inicio;
        private final int ancho;

        private Hueco(int inicio, int ancho) {
            this.inicio = inicio;
            this.ancho = ancho;
        }

        private int getInicio() {
            return inicio;
        }

        private int getAncho() {
            return ancho;
        }

        private int getCentro() {
            return inicio + ancho / 2;
        }
    }
}
