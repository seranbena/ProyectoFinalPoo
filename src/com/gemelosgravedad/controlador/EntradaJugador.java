package com.gemelosgravedad.controlador;

final class EntradaJugador {

    private volatile boolean izquierda;
    private volatile boolean derecha;
    private volatile boolean saltoMantenido;

    void presionarIzquierda() {
        izquierda = true;
    }

    void soltarIzquierda() {
        izquierda = false;
    }

    void presionarDerecha() {
        derecha = true;
    }

    void soltarDerecha() {
        derecha = false;
    }

    int getDireccion() {
        int direccion = 0;
        if (izquierda) {
            direccion--;
        }
        if (derecha) {
            direccion++;
        }
        return direccion;
    }

    boolean intentarSalto() {
        if (saltoMantenido) {
            return false;
        }
        saltoMantenido = true;
        return true;
    }

    void soltarSalto() {
        saltoMantenido = false;
    }

    void reiniciar() {
        izquierda = false;
        derecha = false;
        saltoMantenido = false;
    }
}
