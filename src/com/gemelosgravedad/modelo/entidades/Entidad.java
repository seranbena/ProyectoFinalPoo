package com.gemelosgravedad.modelo.entidades;

import com.gemelosgravedad.modelo.interfaces.Actualizable;
import com.gemelosgravedad.modelo.interfaces.Dibujable;

import java.awt.*;

// Base de las entidades que se actualizan y se dibujan.
public abstract class Entidad implements Actualizable, Dibujable {

    private static final int FOTOGRAMAS_POR_CUADRO = 8;

    private int x;
    private int y;
    private int ancho;
    private int alto;
    private boolean activa;

    protected int contadorAnimacion;

    protected Image[] sprites;

    public Entidad(int x, int y, int ancho, int alto) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.activa = true;
        this.contadorAnimacion = 0;
    }

    @Override
    public abstract void actualizar();

    @Override
    public abstract void dibujar(Graphics2D g);

    public boolean colisionaCon(Entidad otra) {
        return activa && otra.activa
                && x < otra.x + otra.ancho
                && x + ancho > otra.x
                && y < otra.y + otra.alto
                && y + alto > otra.y;
    }

    protected boolean dibujarSprite(Graphics2D g, boolean voltear) {
        return dibujarSprite(g, sprites, voltear);
    }

    protected boolean dibujarSprite(Graphics2D g, Image[] cuadros, boolean voltear) {
        if (cuadros == null || cuadros.length == 0) {
            return false;
        }
        int indice = (contadorAnimacion / FOTOGRAMAS_POR_CUADRO) % cuadros.length;
        Image imagen = cuadros[indice];
        if (imagen == null) {
            return false;
        }
        if (voltear) {
            g.drawImage(imagen, x, y + alto, ancho, -alto, null);
        } else {
            g.drawImage(imagen, x, y, ancho, alto, null);
        }
        return true;
    }

    protected Polygon crearDiamante(int margen, int desplazamientoX, int desplazamientoY) {
        int centroX = x + ancho / 2 + desplazamientoX;
        int centroY = y + alto / 2 + desplazamientoY;
        int izquierda = x + margen + desplazamientoX;
        int derecha = x + ancho - margen + desplazamientoX;
        int arriba = y + margen + desplazamientoY;
        int abajo = y + alto - margen + desplazamientoY;

        Polygon diamante = new Polygon();
        diamante.addPoint(centroX, arriba);
        diamante.addPoint(derecha, centroY);
        diamante.addPoint(centroX, abajo);
        diamante.addPoint(izquierda, centroY);
        return diamante;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getAncho() {
        return ancho;
    }

    public void setAncho(int ancho) {
        this.ancho = ancho;
    }

    public int getAlto() {
        return alto;
    }

    public void setAlto(int alto) {
        this.alto = alto;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }
}
