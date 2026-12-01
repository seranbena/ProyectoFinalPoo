package com.gemelosgravedad.recursos;

import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public final class GestorSonidos {

    public static final String SALTO = "salto";

    public static final String CRISTAL = "cristal";

    public static final String GOLPE = "golpe";

    public static final String GAME_OVER = "gameover";

    public static final String POWER_UP = "powerup";

    private static final String CARPETA_SONIDOS = "sonidos/";
    private static final String EXTENSION = ".wav";
    private static final String MUSICA = "musica";
    private static final float VOLUMEN_MUSICA = 0.30f;
    private static final Map<String, Clip> SONIDOS = new HashMap<>();
    private static Clip musica;

    private GestorSonidos() {
    }

    public static void cargarTodos() {
        cargar(SALTO);
        cargar(CRISTAL);
        cargar(GOLPE);
        cargar(GAME_OVER);
        cargar(POWER_UP);
        musica = cargarClip(CARPETA_SONIDOS + MUSICA + EXTENSION);
        if (musica != null) {
            ajustarVolumen(musica, VOLUMEN_MUSICA);
        }
    }

    private static void cargar(String clave) {
        Clip clip = cargarClip(CARPETA_SONIDOS + clave + EXTENSION);
        if (clip != null) {
            SONIDOS.put(clave, clip);
        }
    }

    private static Clip cargarClip(String ruta) {
        URL url = LocalizadorRecursos.localizar(ruta);
        if (url == null) {
            return null;
        }
        Clip clip = null;
        try (AudioInputStream audio = AudioSystem.getAudioInputStream(url)) {
            clip = AudioSystem.getClip();
            clip.open(audio);
            return clip;
        } catch (UnsupportedAudioFileException | IOException
                | LineUnavailableException | IllegalArgumentException e) {
            if (clip != null) {
                clip.close();
            }
            System.err.println("Sonido no disponible: " + ruta);
            return null;
        }
    }

    public static synchronized void reproducir(String clave) {
        Clip clip = SONIDOS.get(clave);
        if (clip == null) {
            return;
        }
        if (clip.isRunning()) {
            clip.stop();
        }
        clip.setFramePosition(0);
        clip.start();
    }

    public static synchronized void reproducirMusica() {
        if (musica == null || musica.isRunning()) {
            return;
        }
        musica.setFramePosition(0);
        musica.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public static synchronized void detenerMusica() {
        if (musica != null && musica.isRunning()) {
            musica.stop();
        }
    }

    private static void ajustarVolumen(Clip clip, float volumen) {
        try {
            Control control = clip.getControl(FloatControl.Type.MASTER_GAIN);
            if (control instanceof FloatControl) {
                FloatControl ganancia = (FloatControl) control;
                float decibelios = (float) (20.0 * Math.log10(volumen));
                ganancia.setValue(decibelios);
            }
        } catch (IllegalArgumentException e) {
            // Algunos sistemas no permiten cambiar el volumen; se deja igual.
        }
    }
}
