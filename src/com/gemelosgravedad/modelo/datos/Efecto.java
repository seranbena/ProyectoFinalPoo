package com.gemelosgravedad.modelo.datos;

import com.gemelosgravedad.recursos.GestorSonidos;

public enum Efecto {

    CRISTAL(GestorSonidos.CRISTAL),

    POWER_UP(GestorSonidos.POWER_UP),

    GOLPE(GestorSonidos.GOLPE),

    GAME_OVER(GestorSonidos.GAME_OVER);

    private final String claveSonido;

    Efecto(String claveSonido) {
        this.claveSonido = claveSonido;
    }

    public String getClaveSonido() {
        return claveSonido;
    }
}
