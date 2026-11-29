package com.gemelosgravedad.vista.componente;

import javax.swing.*;
import java.awt.*;
import java.util.Locale;

/**
 * Barras negras de cabecera y pie compartidas por las pantallas.
 *
 * <p>Tambien construye los chips de rotulo y la zona de acciones que aparece
 * bajo las tablas. Al reutilizar estas piezas, las pantallas solo declaran su
 * contenido central.</p>
 */
public final class BarraNavegacion {

    private static final int MARGEN_HORIZONTAL = 22;
    private static final int SEPARACION = 16;

    private BarraNavegacion() {
    }

    /**
     * Crea una etiqueta limpia sin forzar mayusculas.
     *
     * @param texto  texto de la etiqueta
     * @param fuente fuente que se aplica
     * @param color  color del texto
     * @return etiqueta configurada
     */
    private static JLabel etiqueta(String texto, Font fuente, Color color) {
        JLabel etiqueta = new JLabel(texto == null ? "" : texto);
        etiqueta.setFont(fuente);
        etiqueta.setForeground(color);
        return etiqueta;
    }

    /**
     * Crea la cabecera oscura con metadato izquierdo, titulo central y metadato
     * derecho.
     *
     * @param izquierda texto del extremo izquierdo
     * @param centro    titulo central
     * @param derecha   texto del extremo derecho
     * @return panel de cabecera
     */
    public static JPanel banda(String izquierda, String centro, String derecha) {
        JPanel barra = new JPanel(new BorderLayout(SEPARACION, 0));
        barra.setBackground(EstiloVisual.NEGRO);
        barra.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, EstiloVisual.CARBON_CLARO),
                BorderFactory.createEmptyBorder(10, MARGEN_HORIZONTAL,
                        10, MARGEN_HORIZONTAL)));

        barra.add(etiqueta(izquierda, EstiloVisual.cuerpo(12), EstiloVisual.GRIS_CLARO),
                BorderLayout.WEST);

        JLabel titulo = etiqueta(centro == null ? "" : centro.toUpperCase(Locale.ROOT),
                EstiloVisual.titulo(19), EstiloVisual.BLANCO);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        barra.add(titulo, BorderLayout.CENTER);

        JLabel derechaEtiqueta = etiqueta(derecha, EstiloVisual.cuerpo(12),
                EstiloVisual.GRIS_CLARO);
        derechaEtiqueta.setHorizontalAlignment(SwingConstants.RIGHT);
        barra.add(derechaEtiqueta, BorderLayout.EAST);
        return barra;
    }

    /**
     * Crea el pie con una linea divisoria suave sobre una barra oscura.
     *
     * @param izquierda leyenda izquierda
     * @param derecha   leyenda derecha
     * @return panel de pie
     */
    public static JPanel pie(String izquierda, String derecha) {
        JPanel barra = new JPanel(new GridLayout(1, 2, SEPARACION, 0));
        barra.setBackground(EstiloVisual.NEGRO);
        barra.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, EstiloVisual.CARBON_CLARO),
                BorderFactory.createEmptyBorder(10, MARGEN_HORIZONTAL,
                        10, MARGEN_HORIZONTAL)));

        barra.add(etiqueta(izquierda, EstiloVisual.cuerpo(12), EstiloVisual.GRIS_CLARO));

        JLabel derechaEtiqueta = etiqueta(derecha, EstiloVisual.cuerpo(12),
                EstiloVisual.GRIS_CLARO);
        derechaEtiqueta.setHorizontalAlignment(SwingConstants.RIGHT);
        barra.add(derechaEtiqueta);

        return barra;
    }

    /**
     * Crea un chip negro con texto corto.
     *
     * @param texto  texto del chip
     * @param fondo  color de fondo
     * @param frente color del texto
     * @return etiqueta configurada como chip
     */
    public static JLabel chip(String texto, Color fondo, Color frente) {
        JLabel chip = new JLabel(texto == null ? "" : texto.toUpperCase(Locale.ROOT));
        chip.setOpaque(true);
        chip.setBackground(fondo);
        chip.setForeground(frente);
        chip.setFont(EstiloVisual.mono(11));
        chip.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        return chip;
    }

    /**
     * Crea una zona de acciones con los botones alineados a la derecha.
     *
     * @param botones botones que se colocan en el extremo derecho
     * @return panel de acciones
     */
    public static JPanel acciones(JComponent... botones) {
        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        acciones.setOpaque(false);
        acciones.setBorder(BorderFactory.createEmptyBorder(14, 0, 0, 0));
        for (JComponent boton : botones) {
            acciones.add(boton);
        }
        return acciones;
    }
}
