package com.gemelosgravedad.vista;

import com.gemelosgravedad.modelo.entidades.Entidad;
import com.gemelosgravedad.modelo.entidades.Jugador;
import com.gemelosgravedad.modelo.juego.EstadoJuego;
import com.gemelosgravedad.vista.componente.EstiloVisual;
import com.gemelosgravedad.vista.dibujo.DibujoCuerda;
import com.gemelosgravedad.vista.dibujo.DibujoFondo;
import com.gemelosgravedad.vista.dibujo.DibujoHud;
import com.gemelosgravedad.vista.dibujo.DibujoPlataformas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

// Panel que dibuja la partida y recibe el teclado.
public final class PanelJuego extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final Color VELO_PAUSA = new Color(5, 5, 5, 220);
    private static final int MARGEN_PIE = 24;
    private static final int ALTO_PIE = 17;
    private static final int ANCHO_PAUSA = 560;
    private static final int ALTO_PAUSA = 310;
    private static final BasicStroke TRAZO_BORDE = new BasicStroke(2f);
    private static final BasicStroke TRAZO_PAUSA = new BasicStroke(1f);

    private transient EstadoJuego estado;

    private boolean pausado;

    private boolean parpadeoVisible = true;

    public PanelJuego() {
        setPreferredSize(new Dimension(EstadoJuego.ANCHO, EstadoJuego.ALTO));
        setBackground(EstiloVisual.CARBON);
        setFocusable(true);
        addMouseListener(new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {
                requestFocusInWindow();
            }
        });
    }

    public void setEstado(EstadoJuego estado) {
        this.estado = estado;
        repaint();
    }

    public void setPausado(boolean pausado) {
        this.pausado = pausado;
    }

    public void setParpadeoVisible(boolean parpadeoVisible) {
        this.parpadeoVisible = parpadeoVisible;
    }

    public void pedirFoco() {
        SwingUtilities.invokeLater(this::requestFocusInWindow);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int tick = estado == null ? 0 : estado.getTick();
            DibujoFondo.dibujar(g2, tick);

            if (estado == null) {
                dibujarMensaje(g2, "PREPARANDO LA PARTIDA...");
                return;
            }

            DibujoPlataformas.dibujar(g2, estado.getPlataformas(), tick);
            DibujoCuerda.dibujar(g2, estado.getJugadorAzul(),
                    estado.getJugadorAmarillo(), tick);

            List<Entidad> copia = estado.obtenerEntidadesCopia();
            for (Entidad entidad : copia) {
                entidad.dibujar(g2);
            }
            dibujarJugadores(g2);
            dibujarRescate(g2, tick);
            DibujoHud.dibujar(g2, estado);
            dibujarPie(g2, tick);
            if (pausado) {
                dibujarPausa(g2);
            }
        } finally {
            g2.dispose();
        }
    }

    private void dibujarJugadores(Graphics2D g) {
        boolean visible = !estado.getMarcador().isInvulnerable() || parpadeoVisible;
        if (!visible) {
            return;
        }
        Jugador azul = estado.getJugadorAzul();
        Jugador amarillo = estado.getJugadorAmarillo();
        azul.dibujar(g);
        amarillo.dibujar(g);
    }

    private void dibujarPie(Graphics2D g, int tick) {
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setFont(EstiloVisual.mono(11));

        String izquierda = "P: Pausa   ·   ESC: Menú";
        g.setColor(EstiloVisual.PAPEL);
        g.drawString(izquierda, MARGEN_PIE, EstadoJuego.ALTO - ALTO_PIE);

        boolean rescate = estado.getJugadorColgado() != null;
        String derecha;
        if (rescate) {
            Jugador colgado = estado.getJugadorColgado();
            if (estado.isDosJugadores()) {
                String tecla = colgado == estado.getJugadorAzul()
                        ? "P2: ↑" : "P1: W";
                derecha = "¡Soga tensa!  " + tecla + " = Rescate";
            } else {
                derecha = "¡Soga tensa!  Espacio = Salto conjunto";
            }
        } else if (estado.isDosJugadores()) {
            derecha = "P1: A/D + W   ·   P2: ←/→ + ↑";
        } else {
            derecha = "Salta entre plataformas · Evita el vacío";
        }
        Color color = rescate
                ? ((tick / 12) % 2 == 0 ? EstiloVisual.ROJO : EstiloVisual.AMARILLO)
                : EstiloVisual.GRIS_CLARO;
        int x = EstadoJuego.ANCHO - MARGEN_PIE
                - g.getFontMetrics().stringWidth(derecha);
        g.setColor(color);
        g.drawString(derecha, x, EstadoJuego.ALTO - ALTO_PIE);
    }

    private void dibujarRescate(Graphics2D g, int tick) {
        Jugador colgado = estado.getJugadorColgado();
        if (colgado == null) {
            return;
        }
        boolean colgadoAbajo = colgado.getSentidoGravedad() == 1;
        int cx = colgado.getX() + colgado.getAncho() / 2;
        String texto;
        if (estado.isDosJugadores()) {
            texto = colgado == estado.getJugadorAzul()
                    ? "P2: ↑  RESCATA" : "P1: W  RESCATA";
        } else {
            texto = "SALTO CONJUNTO: ESPACIO";
        }
        g.setFont(EstiloVisual.mono(10));
        int ancho = g.getFontMetrics().stringWidth(texto) + 18;
        int x = Math.max(14, Math.min(cx - ancho / 2,
                EstadoJuego.ANCHO - ancho - 14));
        int y = colgadoAbajo
                ? colgado.getY() - 38
                : colgado.getY() + colgado.getAlto() + 16;
        y = Math.clamp(y, 70, EstadoJuego.ALTO - 66);

        g.setColor(EstiloVisual.CARBON_CLARO);
        g.fillRect(x + 4, y + 4, ancho, 22);
        g.setColor((tick / 12) % 2 == 0
                ? EstiloVisual.BLANCO : EstiloVisual.GRIS_CLARO);
        g.fillRect(x, y, ancho, 22);
        g.setColor(EstiloVisual.GRIS);
        g.setStroke(TRAZO_BORDE);
        g.drawRect(x, y, ancho, 22);
        g.setColor(EstiloVisual.NEGRO);
        g.drawString(texto, x + 9, y + 15);

        int fy = colgadoAbajo ? y + 22 : y - 9;
        Polygon flecha = new Polygon();
        flecha.addPoint(cx - 9, fy);
        flecha.addPoint(cx + 9, fy);
        flecha.addPoint(cx, fy + (colgadoAbajo ? 9 : -9));
        g.setColor(EstiloVisual.ROJO);
        g.fillPolygon(flecha);
        g.setColor(EstiloVisual.NEGRO);
        g.setStroke(TRAZO_BORDE);
        g.drawPolygon(flecha);
    }

    private void dibujarPausa(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(VELO_PAUSA);
        g.fillRect(0, 0, EstadoJuego.ANCHO, EstadoJuego.ALTO);

        int x = (EstadoJuego.ANCHO - ANCHO_PAUSA) / 2;
        int y = (EstadoJuego.ALTO - ALTO_PAUSA) / 2;

        EstiloVisual.panel(g, x, y, ANCHO_PAUSA, ALTO_PAUSA, EstiloVisual.PAPEL);

        g.setColor(EstiloVisual.CARBON_CLARO);
        g.fillRoundRect(x, y, ANCHO_PAUSA, 68, 18, 18);
        g.fillRect(x, y + 32, ANCHO_PAUSA, 36);

        g.setFont(EstiloVisual.titulo(42));
        g.setColor(EstiloVisual.BLANCO);
        g.drawString("PAUSA", x + 36, y + 56);

        g.setColor(EstiloVisual.BORDE);
        g.setStroke(TRAZO_PAUSA);
        g.drawLine(x + 36, y + 72, x + ANCHO_PAUSA - 36, y + 72);

        g.setFont(EstiloVisual.cuerpo(13));
        g.setColor(EstiloVisual.GRIS);
        g.drawString("Partida congelada", x + 36, y + 98);

        g.setFont(EstiloVisual.titulo(20));
        g.setColor(EstiloVisual.NEGRO);
        g.drawString("P  ·  Continuar", x + 36, y + 148);

        g.setFont(EstiloVisual.cuerpo(14));
        g.setColor(EstiloVisual.NEGRO);
        g.drawString("ESC  ·  Volver al menú", x + 36, y + 182);

        g.setFont(EstiloVisual.cuerpo(12));
        g.setColor(EstiloVisual.GRIS);
        String controles = estado.isDosJugadores()
                ? "P1: A/D/W   ·   P2: ←/→/↑"
                : "←/→ Mover   ·   Espacio Saltar";
        g.drawString(controles, x + 36, y + 220);

        g.setFont(EstiloVisual.cuerpo(11));
        g.setColor(EstiloVisual.GRIS_CLARO);
        g.drawString("La partida está congelada.", x + 36, y + 260);
    }

    private void dibujarMensaje(Graphics2D g, String texto) {
        g.setFont(EstiloVisual.titulo(22));
        FontMetrics medidas = g.getFontMetrics();
        int ancho = medidas.stringWidth(texto) + 64;
        int alto = 72;
        int x = (EstadoJuego.ANCHO - ancho) / 2;
        int y = (EstadoJuego.ALTO - alto) / 2;

        EstiloVisual.panel(g, x, y, ancho, alto, EstiloVisual.PAPEL);
        g.setColor(EstiloVisual.NEGRO);
        g.drawString(texto, x + 32, y + 45);
    }
}
