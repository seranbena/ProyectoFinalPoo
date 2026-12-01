package com.gemelosgravedad.modelo.entidades;

import com.gemelosgravedad.modelo.datos.Plataforma;
import com.gemelosgravedad.recursos.GestorRecursos;

import java.awt.*;
import java.util.List;

// Gemelo controlado por el jugador.
public final class Jugador extends Entidad {

    public static final int ANCHO_NORMAL = 54;

    public static final int ALTO_NORMAL = 60;

    public static final int ANCHO_TURBO = 76;

    public static final int ALTO_TURBO = 84;

    private static final double GRAVEDAD = 0.65;
    private static final double IMPULSO = 16.0;
    private static final double IMPULSO_RESCATE = 0.6;
    private static final int MARGEN_HORIZONTAL = 24;
    private static final int MARGEN_APOYO = 2;
    private static final int DESTELLO_INTERCAMBIO = 22;
    private static final int DESTELLO_RESCATE = 18;

    private static final Color NEGRO = new Color(18, 18, 18);
    private static final Color AMARILLO = new Color(255, 211, 0);
    private static final Color CIAN_ESCUDO = new Color(80, 245, 255);
    private static final Color CIAN_ESCUDO_CLARO = new Color(140, 255, 255);
    private static final Color CIAN_RESPALDO = new Color(110, 248, 255);
    private static final Color NARANJA_TURBO = new Color(255, 145, 0);
    private static final Color NARANJA_RESPALDO = new Color(255, 150, 40);
    private static final Color SOMBRA = new Color(0, 0, 0, 140);

    private static final BasicStroke TRAZO_ESCUDO = new BasicStroke(3f);
    private static final BasicStroke TRAZO_DESTELLO = new BasicStroke(3f);
    private static final BasicStroke TRAZO_COLGANDO = new BasicStroke(3f,
            BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 1f,
            new float[]{6f, 4f}, 0f);
    private static final BasicStroke TRAZO_AURA = new BasicStroke(4f);
    private static final BasicStroke TRAZO_AURA_BORDE = new BasicStroke(2f);
    private static final BasicStroke TRAZO_MARCO = new BasicStroke(7f);
    private static final BasicStroke TRAZO_MARCO_DESTELLO = new BasicStroke(8f);

    private final Color color;
    private final Image[] spritesTurbo;
    private final Image[] spritesEscudo;

    private int sentidoGravedad;
    private double velocidadY;
    private boolean enSuelo;
    private boolean colgando;
    private boolean escudo;
    private boolean turbo;

    private int ultimoX;
    private int ultimoY;
    private int destello;

    public Jugador(int x, int y, int sentidoGravedad, Color color, String carpeta) {
        super(x, y, ANCHO_NORMAL, ALTO_NORMAL);
        this.sentidoGravedad = sentidoGravedad;
        this.color = color;
        this.enSuelo = true;
        this.ultimoX = x;
        this.ultimoY = y;
        this.sprites = GestorRecursos.cargarCuadros(carpeta, 3);
        this.spritesTurbo = GestorRecursos.tintarCuadros(sprites,
                new Color(255, 140, 20), 0.58f);
        this.spritesEscudo = GestorRecursos.tintarCuadros(sprites,
                new Color(80, 245, 255), 0.48f);
    }

    @Override
    public void actualizar() {
        actualizar(List.of());
    }

    public void actualizar(List<Plataforma> plataformas) {
        contadorAnimacion++;
        if (destello > 0) {
            destello--;
        }
        if (colgando) {
            return;
        }

        int anteriorY = getY();
        velocidadY += GRAVEDAD * sentidoGravedad;
        int nuevoY = getY() + (int) Math.round(velocidadY);
        setY(nuevoY);

        boolean apoyo = false;
        if (sentidoGravedad == 1) {
            if (velocidadY >= 0) {
                int borde = buscarApoyoSuperior(plataformas, anteriorY, nuevoY);
                if (borde != Integer.MAX_VALUE) {
                    setY(borde - getAlto());
                    velocidadY = 0;
                    apoyo = true;
                }
            }
        } else if (velocidadY <= 0) {
            int borde = buscarApoyoInferior(plataformas, anteriorY, nuevoY);
            if (borde != Integer.MIN_VALUE) {
                setY(borde);
                velocidadY = 0;
                apoyo = true;
            }
        }

        enSuelo = apoyo;
        if (enSuelo) {
            ultimoX = getX();
            ultimoY = getY();
        }
    }

    private int buscarApoyoSuperior(List<Plataforma> plataformas, int anteriorY, int nuevoY) {
        int mejor = Integer.MAX_VALUE;
        for (Plataforma plataforma : plataformas) {
            if (!plataforma.apoyaA(1)
                    || !plataforma.cubreHorizontalmente(getX(), getAncho())) {
                continue;
            }
            int borde = plataforma.getY();
            if (anteriorY + getAlto() <= borde + MARGEN_APOYO
                    && nuevoY + getAlto() >= borde
                    && borde < mejor) {
                mejor = borde;
            }
        }
        return mejor;
    }

    private int buscarApoyoInferior(List<Plataforma> plataformas, int anteriorY, int nuevoY) {
        int mejor = Integer.MIN_VALUE;
        for (Plataforma plataforma : plataformas) {
            if (!plataforma.apoyaA(-1)
                    || !plataforma.cubreHorizontalmente(getX(), getAncho())) {
                continue;
            }
            int borde = plataforma.bordeInferior();
            if (anteriorY >= borde - MARGEN_APOYO
                    && nuevoY <= borde
                    && borde > mejor) {
                mejor = borde;
            }
        }
        return mejor;
    }

    public void mover(int direccion, int anchoPantalla) {
        if (colgando) {
            return;
        }
        int nuevaX = getX() + direccion;
        int maximo = anchoPantalla - getAncho() - MARGEN_HORIZONTAL;
        if (nuevaX < MARGEN_HORIZONTAL) {
            nuevaX = MARGEN_HORIZONTAL;
        }
        if (nuevaX > maximo) {
            nuevaX = maximo;
        }
        setX(nuevaX);
    }

    public boolean saltar() {
        if (colgando || !enSuelo) {
            return false;
        }
        velocidadY = -IMPULSO * sentidoGravedad;
        enSuelo = false;
        return true;
    }

    public void cambiarTamano(int nuevoAncho, int nuevoAlto) {
        if (colgando) {
            return;
        }
        int altoAnterior = getAlto();
        setAncho(nuevoAncho);
        setAlto(nuevoAlto);
        if (sentidoGravedad == 1) {
            setY(getY() + altoAnterior - nuevoAlto);
        }
    }

    public void intercambiarCon(Jugador otro) {
        Instantanea propio = instantanea();
        Instantanea ajeno = otro.instantanea();
        restaurar(ajeno);
        otro.restaurar(propio);
        destello = DESTELLO_INTERCAMBIO;
        otro.destello = DESTELLO_INTERCAMBIO;
    }

    private Instantanea instantanea() {
        return new Instantanea(getX(), getY(), sentidoGravedad, velocidadY,
                enSuelo, colgando, ultimoX, ultimoY);
    }

    private void restaurar(Instantanea estado) {
        setX(estado.getX());
        setY(estado.getY());
        sentidoGravedad = estado.getSentidoGravedad();
        velocidadY = estado.getVelocidadY();
        enSuelo = estado.isEnSuelo();
        colgando = estado.isColgando();
        ultimoX = estado.getUltimoX();
        ultimoY = estado.getUltimoY();
    }

    public void reaparecer() {
        volverAlPuntoSeguro();
        velocidadY = 0;
        enSuelo = true;
    }

    private void volverAlPuntoSeguro() {
        setX(ultimoX);
        setY(ultimoY);
        colgando = false;
    }

    public void colgar(int y) {
        colgando = true;
        setY(y);
        velocidadY = 0;
        enSuelo = false;
    }

    public void rescatar() {
        volverAlPuntoSeguro();
        velocidadY = -IMPULSO * IMPULSO_RESCATE * sentidoGravedad;
        enSuelo = false;
        destello = DESTELLO_RESCATE;
    }

    public void destacar() {
        destello = DESTELLO_RESCATE;
    }

    public boolean isColgando() {
        return colgando;
    }

    @Override
    public void dibujar(Graphics2D g) {
        if (turbo) {
            dibujarAura(g, NARANJA_TURBO);
        }
        if (escudo) {
            dibujarAura(g, CIAN_ESCUDO);
        }

        Image[] cuadrosActuales = sprites;
        if (turbo && spritesTurbo != null) {
            cuadrosActuales = spritesTurbo;
        } else if (escudo && spritesEscudo != null) {
            cuadrosActuales = spritesEscudo;
        }
        boolean conImagen = dibujarSprite(g, cuadrosActuales, sentidoGravedad < 0);
        if (!conImagen) {
            Color colorBase = color;
            if (turbo) {
                colorBase = NARANJA_RESPALDO;
            } else if (escudo) {
                colorBase = CIAN_RESPALDO;
            }
            dibujarRespaldo(g, colorBase);
        }

        if (escudo) {
            dibujarMarco(g, 6, TRAZO_MARCO, CIAN_ESCUDO_CLARO, TRAZO_ESCUDO);
        }
        if (destello > 0) {
            dibujarMarco(g, 5, TRAZO_MARCO_DESTELLO, AMARILLO, TRAZO_DESTELLO);
        }
        if (colgando) {
            dibujarMarco(g, 5, TRAZO_MARCO, AMARILLO, TRAZO_COLGANDO);
        }
    }

    private void dibujarMarco(Graphics2D g, int margen, BasicStroke trazoExterno,
                              Color colorInterno, BasicStroke trazoInterno) {
        int x = getX() - margen;
        int y = getY() - margen;
        int ancho = getAncho() + margen * 2;
        int alto = getAlto() + margen * 2;
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(NEGRO);
        g2.setStroke(trazoExterno);
        g2.drawRect(x, y, ancho, alto);
        g2.setColor(colorInterno);
        g2.setStroke(trazoInterno);
        g2.drawRect(x, y, ancho, alto);
        g2.dispose();
    }

    private void dibujarAura(Graphics2D g, Color colorAura) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(colorAura);
        g2.setStroke(TRAZO_AURA);
        g2.drawRect(getX() - 8, getY() - 8, getAncho() + 16, getAlto() + 16);
        g2.setColor(NEGRO);
        g2.setStroke(TRAZO_AURA_BORDE);
        g2.drawRect(getX() - 12, getY() - 12, getAncho() + 24, getAlto() + 24);
        g2.dispose();
    }

    private void dibujarRespaldo(Graphics2D g, Color colorBase) {
        int x = getX();
        int y = getY();
        int ancho = getAncho();
        int alto = getAlto();
        boolean invertido = sentidoGravedad < 0;

        g.setColor(SOMBRA);
        g.fillRect(x + 4, y + 4, ancho, alto);
        g.setColor(NEGRO);
        g.fillRect(x, y, ancho, alto);
        g.setColor(colorBase.darker());
        g.fillRect(x + 4, y + 4, ancho - 8, alto - 8);
        g.setColor(colorBase);
        g.fillRect(x + 8, y + 8, ancho - 16, alto - 20);

        int ojosY = invertido ? y + alto - 26 : y + 15;
        g.setColor(Color.WHITE);
        g.fillRect(x + 12, ojosY, 12, 12);
        g.fillRect(x + ancho - 24, ojosY, 12, 12);
        g.setColor(NEGRO);
        g.fillRect(x + 16, ojosY + 4, 5, 5);
        g.fillRect(x + ancho - 20, ojosY + 4, 5, 5);

        g.setColor(NEGRO);
        g.fillRect(x + ancho / 2 - 2, y + 10, 4, alto - 20);
        g.setColor(colorBase.brighter());
        g.fillRect(x + ancho / 2 - 5, invertido ? y + alto - 9 : y + 2, 10, 7);
        g.setColor(NEGRO);
        g.fillRect(x + ancho / 2 - 2, invertido ? y + alto - 6 : y + 6, 4, 4);
    }

    public boolean isEscudo() {
        return escudo;
    }

    public void setEscudo(boolean escudo) {
        this.escudo = escudo;
    }

    public boolean isTurbo() {
        return turbo;
    }

    public void setTurbo(boolean turbo) {
        this.turbo = turbo;
    }

    public int getSentidoGravedad() {
        return sentidoGravedad;
    }

    public boolean isEnSuelo() {
        return enSuelo;
    }

    private static final class Instantanea {

        private final int x;
        private final int y;
        private final int sentidoGravedad;
        private final double velocidadY;
        private final boolean enSuelo;
        private final boolean colgando;
        private final int ultimoX;
        private final int ultimoY;

        private Instantanea(int x, int y, int sentidoGravedad, double velocidadY,
                            boolean enSuelo, boolean colgando, int ultimoX, int ultimoY) {
            this.x = x;
            this.y = y;
            this.sentidoGravedad = sentidoGravedad;
            this.velocidadY = velocidadY;
            this.enSuelo = enSuelo;
            this.colgando = colgando;
            this.ultimoX = ultimoX;
            this.ultimoY = ultimoY;
        }

        private int getX() {
            return x;
        }

        private int getY() {
            return y;
        }

        private int getSentidoGravedad() {
            return sentidoGravedad;
        }

        private double getVelocidadY() {
            return velocidadY;
        }

        private boolean isEnSuelo() {
            return enSuelo;
        }

        private boolean isColgando() {
            return colgando;
        }

        private int getUltimoX() {
            return ultimoX;
        }

        private int getUltimoY() {
            return ultimoY;
        }
    }
}
