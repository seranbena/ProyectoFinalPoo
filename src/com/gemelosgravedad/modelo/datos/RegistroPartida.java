package com.gemelosgravedad.modelo.datos;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class RegistroPartida {

    public static final int TAMANO_TOP = 3;

    private static final Comparator<Puntaje> ORDEN_TOP = Comparator
            .comparingInt(Puntaje::getPuntos)
            .thenComparingInt(Puntaje::getSegundos)
            .reversed();

    private final List<Puntaje> partidas = new ArrayList<>();

    public void agregar(Puntaje puntaje) {
        if (puntaje != null) {
            partidas.add(puntaje);
        }
    }

    public List<Puntaje> obtenerTop3() {
        List<Puntaje> copia = new ArrayList<>(partidas);
        copia.sort(ORDEN_TOP);

        List<Puntaje> top = new ArrayList<>();
        for (int i = 0; i < copia.size() && i < TAMANO_TOP; i++) {
            top.add(copia.get(i));
        }
        return top;
    }
}
