package logica;
import personajes.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class JuegoManager {

    private int puntuacion = 0;
    private Nave nave;
    private ArrayList<Enemigos> enemigos;

    private ArrayList<Disparo> disparosJugador;
    private ArrayList<Disparo> disparosEnemigos;
    private ArrayList<Rectangle> barreras;

    private DisparoManager disparoJugadorManager;

    public int getPuntuacion() { return puntuacion; }

    private DisparoManager disparoEnemigoManager;
    private EnemigoManager enemigoManager;

    private Random rand = new Random();

    private long ultimoDisparoEnemigo = 0;
    private final long cooldownEnemigo = 100;

    private boolean gameOver = false;

    public JuegoManager(Nave nave,
                        ArrayList<Enemigos> enemigos,
                        ArrayList<Disparo> disparosJugador,
                        ArrayList<Disparo> disparosEnemigos,
                        ArrayList<Rectangle> barreras) {

        this.nave = nave;
        this.enemigos = enemigos;
        this.disparosJugador = disparosJugador;
        this.disparosEnemigos = disparosEnemigos;
        this.barreras = barreras;

        disparoJugadorManager = new DisparoManager(disparosJugador);
        disparoEnemigoManager = new DisparoManager(disparosEnemigos);
        enemigoManager = new EnemigoManager(enemigos);

    }

    public void actualizar(int width) {

        if (gameOver) return;

        enemigoManager.mover(width);

        disparoJugadorManager.actualizarJugador();
        disparoEnemigoManager.actualizarEnemigos();

        disparoEnemigo();

        detectarColisiones();
    }

    private void disparoEnemigo() {
        long ahora = System.currentTimeMillis();

        if (ahora - ultimoDisparoEnemigo > cooldownEnemigo && !enemigos.isEmpty()) {

            int aleatorio = rand.nextInt(enemigos.size());
            Enemigos e = enemigos.get(aleatorio);

            disparosEnemigos.add(new Disparo(e.getX() + 35, e.getY(), 1));

            ultimoDisparoEnemigo = ahora;
        }
    }

    private void detectarColisiones() {

        for (int i = 0; i < disparosJugador.size(); i++) {
            Disparo d = disparosJugador.get(i);

            for (int j = 0; j < enemigos.size(); j++) {
                Enemigos e = enemigos.get(j);

                if (d.getBounds().intersects(e.getBounds())) {
                    disparosJugador.remove(i);
                    enemigos.remove(j);
                    puntuacion += 100;
                    i--;
                    break;
                }
            }
        }

        for (Disparo d : disparosEnemigos) {
            if (d.getBounds().intersects(nave.getBounds())) {
                gameOver = true;
                break;
            }
        }

        for (Enemigos e : enemigos) {
            if (e.getBounds().intersects(nave.getBounds())) {
                gameOver = true;
                break;
            }
        }

        for (int i = 0; i < disparosJugador.size(); i++) {
            Disparo d = disparosJugador.get(i);
            for (int j = 0; j < barreras.size(); j++) {
                Rectangle r = barreras.get(j);
                if (d.getBounds().intersects(r)) {
                    disparosJugador.remove(i);
                    barreras.remove(j);
                    i--;
                    break;
                }
            }
        }

        for (int i = 0; i < disparosEnemigos.size(); i++) {
            Disparo d = disparosEnemigos.get(i);
            for (int j = 0; j < barreras.size(); j++) {
                Rectangle r = barreras.get(j);
                if (d.getBounds().intersects(r)) {
                    disparosEnemigos.remove(i);
                    barreras.remove(j);
                    i--;
                    break;
                }
            }
        }

    }

    public boolean isGameOver() {
        return gameOver;
    }
}
