package personajes;

import java.awt.*;

public class Disparo extends Personaje {

    private int direccion; // 1 = abajo, -1 = arriba

    public Disparo(int x, int y, int direccion) {
        super(x, y, 5, 15, 15);
        this.direccion = direccion;
    }

    public void actualizar() {
        y -= velocidad;
    }
    public void actualizarEnemigo() {
        y += velocidad;
    }

    public boolean fueraDePantallaJugador() {
        return y < 0;
    }

    public boolean fueraDePantallaEnemigo() {
        return y > 800;
    }

    @Override
    public void dibujar(Graphics2D g2) {
        g2.setColor(Color.RED);
        g2.fillRect(x, y, ancho, alto);
    }

}