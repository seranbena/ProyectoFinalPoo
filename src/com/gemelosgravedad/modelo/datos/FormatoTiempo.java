package com.gemelosgravedad.modelo.datos;

import java.util.Locale;

public final class FormatoTiempo {

    private static final int SEGUNDOS_POR_MINUTO = 60;

    private FormatoTiempo() {
    }

    public static String formatear(int segundos) {
        int segundosSeguros = Math.max(0, segundos);
        return String.format(Locale.ROOT, "%02d:%02d",
                segundosSeguros / SEGUNDOS_POR_MINUTO,
                segundosSeguros % SEGUNDOS_POR_MINUTO);
    }
}
