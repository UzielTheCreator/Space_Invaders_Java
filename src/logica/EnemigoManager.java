package logica;

import personajes.Enemigos;

import java.util.ArrayList;

public class EnemigoManager {

    private ArrayList<Enemigos> enemigos;

    private int direccion = 1;
    private int velocidad = 2;
    private int bajar = 20;

    public EnemigoManager(ArrayList<Enemigos> enemigos) {
        this.enemigos = enemigos;
    }

    public void mover(int width) {

        boolean tocarBorde = false;

        for (Enemigos e : enemigos) {
            int siguienteX = e.getX() + direccion * velocidad;

            if (siguienteX <= 0 || siguienteX + e.getAncho() >= width) {
                tocarBorde = true;
                break;
            }
        }

        if (tocarBorde) {
            direccion *= -1;

            for (Enemigos e : enemigos) {
                e.moverLibre(0, bajar);
            }

        } else {
            for (Enemigos e : enemigos) {
                e.moverLibre(direccion * velocidad, 0);
            }
        }
    }

    public ArrayList<Enemigos> getEnemigos() {
        return enemigos;
    }
}