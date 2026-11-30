package com.gemelosgravedad.modelo.entidades;

public abstract class EntidadDesplazable extends Entidad {

    private static final int MARGEN_SALIDA_POR_DEFECTO = 30;

    private final int margenSalida;
    private double velocidad;
    private double posicionX;

    protected EntidadDesplazable(int x, int y, int ancho, int alto, double velocidad) {
        this(x, y, ancho, alto, velocidad, MARGEN_SALIDA_POR_DEFECTO);
    }

    protected EntidadDesplazable(int x, int y, int ancho, int alto,
                                 double velocidad, int margenSalida) {
        super(x, y, ancho, alto);
        this.velocidad = velocidad;
        this.posicionX = x;
        this.margenSalida = margenSalida;
    }

    @Override
    public void actualizar() {
        contadorAnimacion++;
        posicionX -= velocidad;
        setX((int) Math.round(posicionX));
        if (getX() + getAncho() < -margenSalida) {
            setActiva(false);
        }
    }

    protected void aumentarVelocidad(double incremento) {
        velocidad += incremento;
    }
}
