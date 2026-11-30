package com.gemelosgravedad.modelo.datos;

// Resultado de una partida que se guarda en el historial.
public final class Puntaje {

    public static final int NOMBRE_MAXIMO = 20;
    public static final int NOMBRE_MAXIMO_2P = 12;

    private static final String NOMBRE_POR_DEFECTO = "SIN NOMBRE";
    private static final String FECHA_POR_DEFECTO = "sin fecha";
    private static final String SEPARADOR_CAMPOS = ";";
    private static final String SUSTITUTO_SEPARADOR = " ";
    private static final int CAMPOS_MINIMOS = 4;

    private final String nombre;
    private final int puntos;
    private final int segundos;
    private final String fecha;

    public Puntaje(String nombre, int puntos, int segundos, String fecha) {
        this.nombre = limpiarNombre(nombre);
        this.puntos = puntos;
        this.segundos = segundos;
        this.fecha = limpiarFecha(fecha);
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntos() {
        return puntos;
    }

    public int getSegundos() {
        return segundos;
    }

    public String getFecha() {
        return fecha;
    }

    private static String limpiarNombre(String texto) {
        if (texto == null) {
            return NOMBRE_POR_DEFECTO;
        }
        String limpio = texto.replace(SEPARADOR_CAMPOS, SUSTITUTO_SEPARADOR)
                .replace("\n", SUSTITUTO_SEPARADOR)
                .trim();
        if (limpio.length() > NOMBRE_MAXIMO) {
            return limpio.substring(0, NOMBRE_MAXIMO);
        }
        return limpio;
    }

    private static String limpiarFecha(String texto) {
        if (texto == null || texto.isBlank()) {
            return FECHA_POR_DEFECTO;
        }
        return texto.replace(SEPARADOR_CAMPOS, SUSTITUTO_SEPARADOR);
    }

    public String getTiempoTexto() {
        return FormatoTiempo.formatear(segundos);
    }

    public String aLinea() {
        return nombre + SEPARADOR_CAMPOS + puntos + SEPARADOR_CAMPOS
                + segundos + SEPARADOR_CAMPOS + fecha;
    }

    public static Puntaje desdeLinea(String linea) {
        if (linea == null) {
            return null;
        }
        String[] partes = linea.split(SEPARADOR_CAMPOS, -1);
        if (partes.length < CAMPOS_MINIMOS) {
            return null;
        }
        try {
            int puntos = Integer.parseInt(partes[1].trim());
            int segundos = Integer.parseInt(partes[2].trim());
            return new Puntaje(partes[0], puntos, segundos, partes[3]);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
