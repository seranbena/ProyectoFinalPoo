package com.gemelosgravedad.modelo.entidades;

public abstract class ObjetoFlotante extends EntidadDesplazable {

    private final double baseY;
    private final double amplitud;
    private final double velocidadAngular;
    private double angulo;

    protected ObjetoFlotante(int x, int y, int ancho, int alto, double velocidad,
                             double amplitud, double velocidadAngular) {
        super(x, y, ancho, alto, velocidad);
        this.baseY = y;
        this.amplitud = amplitud;
        this.velocidadAngular = velocidadAngular;
        this.angulo = 0;
    }

    protected void actualizarFlotacion() {
        angulo += velocidadAngular;
        setY((int) Math.round(baseY + Math.sin(angulo) * amplitud));
    }
}
