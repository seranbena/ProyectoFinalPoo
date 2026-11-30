package com.gemelosgravedad.modelo.entidades;

import com.gemelosgravedad.recursos.GestorRecursos;

// Base de los enemigos que se mueven por el escenario.
public abstract class Enemigo extends EntidadDesplazable {

    protected Enemigo(int x, int y, int ancho, int alto, double velocidad,
                      String carpetaSprites, int cantidadCuadros) {
        super(x, y, ancho, alto, velocidad);
        this.sprites = GestorRecursos.cargarCuadros(carpetaSprites, cantidadCuadros);
    }

    public void acelerar(double incremento) {
        aumentarVelocidad(incremento);
    }
}
