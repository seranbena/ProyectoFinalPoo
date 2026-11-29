package com.gemelosgravedad.vista.componente;

import java.awt.*;

/**
 * Paleta, tipografia y trazos del estilo minimalista.
 *
 * <p>Superficies planas, esquinas suaves y acentos de color contenidos. Al
 * centralizar colores y fuentes, las pantallas comparten una identidad visual
 * serena y legible sin bordes gruesos ni sombras duras.</p>
 */
public final class EstiloVisual {

    private static final BasicStroke TRAZO_PANEL = new BasicStroke(1.2f);
    private static final BasicStroke TRAZO_BORDE_JUEGO = new BasicStroke(1.5f);

    /**
     * Negro neutro profundo usado en textos y superficies oscuras.
     */
    public static final Color NEGRO = new Color(18, 18, 18);

    /**
     * Fondo oscuro neutro de la partida.
     */
    public static final Color CARBON = new Color(12, 12, 12);

    /**
     * Variante clara del carbon para bloques apagados.
     */
    public static final Color CARBON_CLARO = new Color(36, 36, 36);

    /**
     * Papel claro neutro usado en tarjetas y paneles.
     */
    public static final Color PAPEL = new Color(245, 245, 245);

    /**
     * Blanco para tarjetas y textos sobre fondos oscuros.
     */
    public static final Color BLANCO = new Color(255, 255, 255);

    /**
     * Blanco con borde oscuro definido para hacer juego con elementos negros.
     */
    public static final Color BLANCO_BORDE = new Color(252, 252, 252);

    /**
     * Rojo suave de peligro y acentos principales.
     */
    public static final Color ROJO = new Color(225, 100, 100);

    /**
     * Azul suave del gemelo 01 y de los elementos de navegacion.
     */
    public static final Color AZUL = new Color(91, 124, 250);

    /**
     * Amarillo suave de avisos y del gemelo 02.
     */
    public static final Color AMARILLO = new Color(242, 201, 76);

    /**
     * Verde de enemigos voladores y estados correctos.
     */
    public static final Color VERDE = new Color(91, 191, 163);

    /**
     * Morado del orbe de cambio.
     */
    public static final Color MORADO = new Color(167, 139, 219);

    /**
     * Gris medio para textos secundarios.
     */
    public static final Color GRIS = new Color(115, 115, 115);

    /**
     * Gris claro para textos sobre fondos oscuros.
     */
    public static final Color GRIS_CLARO = new Color(165, 165, 165);

    /**
     * Borde fino de tarjetas, campos y separadores.
     */
    public static final Color BORDE = new Color(224, 224, 224);

    private static final String FUENTE_TITULO = "Segoe UI";
    private static final String FUENTE_CUERPO = "Segoe UI";
    private static final String FUENTE_MONO = "Consolas";
    private static final int RADIO_PANEL = 18;

    private EstiloVisual() {
    }

    /**
     * Devuelve la fuente de titulares.
     *
     * @param tamano tamano en puntos
     * @return fuente negrita de titulo
     */
    public static Font titulo(int tamano) {
        return new Font(FUENTE_TITULO, Font.BOLD, tamano);
    }

    /**
     * Devuelve la fuente de etiquetas y rotulos cortos.
     *
     * @param tamano tamano en puntos
     * @return fuente negrita para etiquetas
     */
    public static Font etiqueta(int tamano) {
        return new Font(FUENTE_TITULO, Font.BOLD, tamano);
    }

    /**
     * Devuelve la fuente de textos de lectura.
     *
     * @param tamano tamano en puntos
     * @return fuente normal para parrafos y descripciones
     */
    public static Font cuerpo(int tamano) {
        return new Font(FUENTE_CUERPO, Font.PLAIN, tamano);
    }

    /**
     * Devuelve la fuente monoespaciada en negrita.
     *
     * @param tamano tamano en puntos
     * @return fuente monoespaciada negrita
     */
    public static Font mono(int tamano) {
        return new Font(FUENTE_MONO, Font.BOLD, tamano);
    }

    /**
     * Devuelve la fuente monoespaciada normal.
     *
     * @param tamano tamano en puntos
     * @return fuente monoespaciada sin negrita
     */
    public static Font monoNormal(int tamano) {
        return new Font(FUENTE_MONO, Font.PLAIN, tamano);
    }

    /**
     * Dibuja un panel redondeado plano con borde fino.
     *
     * @param g     contexto grafico
     * @param x     coordenada horizontal del borde izquierdo
     * @param y     coordenada vertical del borde superior
     * @param ancho ancho del panel
     * @param alto  alto del panel
     * @param fondo color de relleno
     */
    public static void panel(Graphics2D g, int x, int y, int ancho, int alto,
                             Color fondo) {
        Object anterior = g.getRenderingHint(RenderingHints.KEY_ANTIALIASING);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        boolean conBordeOscuro = BLANCO_BORDE.equals(fondo);
        g.setColor(fondo);
        g.fillRoundRect(x, y, ancho, alto, RADIO_PANEL, RADIO_PANEL);
        if (conBordeOscuro) {
            g.setColor(NEGRO);
            g.setStroke(TRAZO_BORDE_JUEGO);
        } else {
            g.setColor(esOscuro(fondo) ? new Color(255, 255, 255, 36) : BORDE);
            g.setStroke(TRAZO_PANEL);
        }
        g.drawRoundRect(x, y, ancho - 1, alto - 1, RADIO_PANEL, RADIO_PANEL);

        if (anterior != null) {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, anterior);
        }
    }

    /**
     * Dibuja una linea divisoria suave con un acento de color contenido.
     *
     * @param g     contexto grafico
     * @param x     coordenada horizontal del borde izquierdo
     * @param y     coordenada vertical del borde superior
     * @param ancho ancho de la franja
     * @param alto  alto de la franja
     * @param color color del acento
     */
    public static void franjas(Graphics2D g, int x, int y, int ancho, int alto,
                               Color color) {
        g.setColor(CARBON);
        g.fillRect(x, y, ancho, alto);
        g.setColor(conAlfa(color, 150));
        g.fillRect(x, y, ancho, Math.max(1, Math.min(2, alto)));
    }

    /**
     * Dibuja una cruz de referencia discreta para la rejilla tecnica.
     *
     * @param g     contexto grafico
     * @param x     centro horizontal de la cruz
     * @param y     centro vertical de la cruz
     * @param tam   longitud de los brazos
     * @param color color de la cruz
     */
    public static void cruz(Graphics2D g, int x, int y, int tam, Color color) {
        g.setColor(color);
        g.fillRect(x - tam / 2, y, tam, 1);
        g.fillRect(x, y - tam / 2, 1, tam);
    }

    /**
     * Devuelve negro o blanco segun el contraste del fondo.
     *
     * @param fondo color de fondo
     * @return color de texto con mayor contraste
     */
    public static Color textoSobre(Color fondo) {
        return brillo(fondo) > 150 ? NEGRO : BLANCO;
    }

    /**
     * Indica si un color es lo bastante oscuro para usar bordes claros.
     *
     * @param color color que se quiere evaluar
     * @return {@code true} si el color es oscuro
     */
    public static boolean esOscuro(Color color) {
        return brillo(color) < 110;
    }

    /**
     * Oscurece un color mezclandolo con el tono base.
     *
     * @param color    color original
     * @param cantidad proporcion entre cero y uno
     * @return color oscurecido
     */
    public static Color oscurecer(Color color, float cantidad) {
        return mezclar(color, NEGRO, cantidad);
    }

    /**
     * Mezcla dos colores de forma lineal.
     *
     * @param base    color de partida
     * @param mezcla  color que se agrega
     * @param cantidad proporcion entre cero y uno
     * @return color resultante
     */
    public static Color mezclar(Color base, Color mezcla, float cantidad) {
        float factor = Math.max(0f, Math.min(1f, cantidad));
        return new Color(
                Math.round(base.getRed() + (mezcla.getRed() - base.getRed()) * factor),
                Math.round(base.getGreen() + (mezcla.getGreen() - base.getGreen()) * factor),
                Math.round(base.getBlue() + (mezcla.getBlue() - base.getBlue()) * factor),
                base.getAlpha());
    }

    /**
     * Devuelve una copia del color con la transparencia indicada.
     *
     * @param color color original
     * @param alfa  transparencia entre cero y 255
     * @return color con la nueva transparencia
     */
    public static Color conAlfa(Color color, int alfa) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(),
                Math.max(0, Math.min(255, alfa)));
    }

    /**
     * Calcula el brillo perceptual de un color.
     *
     * @param color color que se quiere medir
     * @return brillo entre cero y 255
     */
    private static int brillo(Color color) {
        return (color.getRed() * 299 + color.getGreen() * 587
                + color.getBlue() * 114) / 1000;
    }
}
