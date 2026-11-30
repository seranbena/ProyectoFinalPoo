package com.gemelosgravedad.vista.pantalla;

import com.gemelosgravedad.modelo.juego.EstadoJuego;
import com.gemelosgravedad.vista.componente.BarraNavegacion;
import com.gemelosgravedad.vista.componente.PanelFondo;

import java.awt.*;

public abstract class PantallaBase extends PanelFondo {

    private static final long serialVersionUID = 1L;

    protected static final String RUTA_FONDO = "imagenes/fondo_bienvenida.png";

    protected PantallaBase() {
        super(RUTA_FONDO);
    }

    protected final void montar(String izquierda, String centro, String derecha,
                                Component contenido, String pieIzquierda,
                                String pieDerecha) {
        setPreferredSize(new Dimension(EstadoJuego.ANCHO, EstadoJuego.ALTO));
        setLayout(new BorderLayout());
        add(BarraNavegacion.banda(izquierda, centro, derecha), BorderLayout.NORTH);
        add(contenido, BorderLayout.CENTER);
        add(BarraNavegacion.pie(pieIzquierda, pieDerecha), BorderLayout.SOUTH);
    }
}
