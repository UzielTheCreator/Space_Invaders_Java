package main;

import logica.JuegoManager;
import personajes.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class Lienzo extends JPanel {

    private Timer timer;

    private Nave nave;

    private ArrayList<Enemigos> enemigos = new ArrayList<>();
    private ArrayList<Disparo> disparosJugador = new ArrayList<>();
    private ArrayList<Disparo> disparosEnemigos = new ArrayList<>();
    private ArrayList<Rectangle> barreras = new ArrayList<>();

    private JuegoManager gameManager;

    private boolean izquierda, derecha;

    private long ultimoDisparo = 0;
    private final long cooldown = 300;

    public Lienzo() {

        setFocusable(true);
        setDoubleBuffered(true);
        setBackground(Color.BLACK);

        nave = new Nave(350, 650);

        agregarEnemigos();
        agregarBarreras();

        gameManager = new JuegoManager(
                nave,
                enemigos,
                disparosJugador,
                disparosEnemigos,
                barreras
        );

        addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {

                switch (e.getKeyCode()) {

                    case KeyEvent.VK_A: izquierda = true; break;
                    case KeyEvent.VK_D: derecha = true; break;

                    case KeyEvent.VK_SPACE:
                        long ahora = System.currentTimeMillis();

                        if (ahora - ultimoDisparo > cooldown) {
                            disparosJugador.add(
                                    new Disparo(nave.getX() + 25, nave.getY(), -1)
                            );
                            ultimoDisparo = ahora;
                        }
                        break;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {

                switch (e.getKeyCode()) {
                    case KeyEvent.VK_A: izquierda = false; break;
                    case KeyEvent.VK_D: derecha = false; break;
                }
            }
        });

        timer = new Timer(16, e -> {

            if (!gameManager.isGameOver()) {

                moverNave();

                gameManager.actualizar(getWidth());
            }

            repaint();
        });

        timer.start();
    }

    private void moverNave() {

        int dx = 0;

        if (izquierda) dx -= nave.getVelocidad();
        if (derecha) dx += nave.getVelocidad();

        nave.mover(dx, 0, getWidth(), getHeight());
    }
    private void agregarEnemigos() {

        int filas = 7;
        int columnas = 15;

        int inicioX = 70;
        int inicioY = 20;

        int espacioX = 40;
        int espacioY = 40;

        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {

                int x = inicioX + col * espacioX;
                int y = inicioY + fila * espacioY;

                int tipo = fila % 3;

                enemigos.add(new Enemigos(x, y, tipo));
            }
        }
    }
    private void agregarBarreras() {

        int inicioX = 120;
        int inicioY = 500;

        int bloque = 10;

        for (int estructura = 0; estructura < 4; estructura++) {

            int offsetX = estructura * 150;

            for (int fila = 0; fila < 5; fila++) {
                for (int col = 0; col < 8; col++) {

                    if ((fila >= 3) && (col == 3 || col == 4)) {
                        continue;
                    }

                    barreras.add(
                            new Rectangle(
                                    inicioX + offsetX + col * bloque,
                                    inicioY + fila * bloque,
                                    bloque,
                                    bloque
                            )
                    );
                }
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        nave.dibujar(g2);

        for (Enemigos e : enemigos) e.dibujar(g2);
        for (Disparo d : disparosJugador) d.dibujar(g2);
        for (Disparo d : disparosEnemigos) d.dibujar(g2);

        g2.setColor(Color.GREEN);

        for (Rectangle r : barreras) {
            g2.fill(r);
        }


        String puntuacion = String.valueOf(gameManager.getPuntuacion());
        g2.setColor(Color.GREEN);
        g2.setFont(new Font("Consolas", Font.BOLD, 20));
        g2.drawString("puntuacion: " + puntuacion, 20, 40);

        if (gameManager.isGameOver()) {

            g2.setColor(Color.RED);
            g2.setFont(new Font("Arial", Font.BOLD, 50));

            String texto = "GAME OVER";

            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(texto)) / 2;
            int y = getHeight() / 2;

            g2.drawString(texto, x, y);
        }

    }
}