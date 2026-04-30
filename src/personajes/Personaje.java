package personajes;

import java.awt.*;
import java.awt.image.BufferedImage;

public abstract class Personaje {

    protected int x, y;
    protected int ancho, alto;
    protected int velocidad;
    protected BufferedImage imagen;

    public Personaje(int x, int y, int ancho, int alto, int velocidad) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.velocidad = velocidad;
    }

    public void mover(int dx, int dy, int limiteW, int limiteH) {
        x += dx;
        y += dy;

        x = Math.max(0, Math.min(x, limiteW - ancho));
        y = Math.max(0, Math.min(y, limiteH - alto));
    }

    public void dibujar(Graphics2D g2){
        if (imagen != null) {
            g2.drawImage(imagen, x, y, ancho, alto, null);
        } else {
            g2.setColor(Color.WHITE);
            g2.fillRect(x, y, ancho, alto);
        }
    }

    public void moverLibre(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public int getAncho() { return ancho; }
    public int getY() { return y; }
    public int getX() { return x; }
    public int getVelocidad() { return velocidad; }

    public Rectangle getBounds() { return new Rectangle(x, y, ancho, alto); }
}