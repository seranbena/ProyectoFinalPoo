package com.gemelosgravedad.modelo.datos;

import java.awt.*;

public enum TipoPowerUp {

    ESCUDO(8, "sprites/powerup_escudo.png", "E", new Color(0, 209, 209)),

    TURBO(7, "sprites/powerup_turbo.png", "T", new Color(255, 116, 20));

    private final int duracionSegundos;
    private final String rutaSprite;
    private final String letra;
    private final Color color;

    TipoPowerUp(int duracionSegundos, String rutaSprite, String letra, Color color) {
        this.duracionSegundos = duracionSegundos;
        this.rutaSprite = rutaSprite;
        this.letra = letra;
        this.color = color;
    }

    public int getDuracionSegundos() {
        return duracionSegundos;
    }

    public String getRutaSprite() {
        return rutaSprite;
    }

    public String getLetra() {
        return letra;
    }

    public Color getColor() {
        return color;
    }
}
