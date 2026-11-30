package com.gemelosgravedad.modelo.datos;

// Bloque del escenario que sostiene a los gemelos.
public final class Plataforma {

    private static final int MARGEN_APOYO = 6;

    private final int x;
    private final int y;
    private final int ancho;
    private final int alto;
    private final Tipo tipo;

    public Plataforma(int x, int y, int ancho, int alto, Tipo tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("Falta el tipo de plataforma");
        }
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.tipo = tipo;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public enum Tipo {
        SUELO,
        FLOTANTE,
        TECHO;

        public boolean apoyaA(int sentidoGravedad) {
            if (sentidoGravedad == 1) {
                return this != TECHO;
            }
            return this != SUELO;
        }
    }

    public boolean cubreHorizontalmente(int cuerpoX, int cuerpoAncho) {
        return cuerpoX + cuerpoAncho > x + MARGEN_APOYO
                && cuerpoX < x + ancho - MARGEN_APOYO;
    }

    public boolean apoyaA(int sentidoGravedad) {
        return tipo.apoyaA(sentidoGravedad);
    }

    public int bordeInferior() {
        return y + alto;
    }
}
