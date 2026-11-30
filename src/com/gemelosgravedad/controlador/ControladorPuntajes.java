package com.gemelosgravedad.controlador;

import com.gemelosgravedad.modelo.datos.Puntaje;
import com.gemelosgravedad.modelo.datos.RegistroPartida;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

// Lee y guarda el historial de partidas.
public final class ControladorPuntajes {

    private static final Path ARCHIVO = Path.of("data", "historial.txt");
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", Locale.ROOT);

    public String obtenerFechaActual() {
        return LocalDateTime.now().format(FORMATO_FECHA);
    }

    public boolean guardar(Puntaje puntaje) {
        if (puntaje == null) {
            return false;
        }
        try {
            Path carpeta = ARCHIVO.getParent();
            if (carpeta != null) {
                Files.createDirectories(carpeta);
            }
            Files.writeString(ARCHIVO, puntaje.aLinea() + System.lineSeparator(),
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            return true;
        } catch (IOException e) {
            System.err.println("No se pudo guardar el historial: " + e.getMessage());
            return false;
        }
    }

    public RegistroPartida cargar() {
        RegistroPartida registro = new RegistroPartida();
        if (!Files.exists(ARCHIVO)) {
            return registro;
        }
        try {
            List<String> lineas = Files.readAllLines(ARCHIVO, StandardCharsets.UTF_8);
            for (String linea : lineas) {
                Puntaje puntaje = Puntaje.desdeLinea(linea);
                if (puntaje != null) {
                    registro.agregar(puntaje);
                }
            }
        } catch (IOException e) {
            System.err.println("No se pudo leer el historial: " + e.getMessage());
        }
        return registro;
    }
}
