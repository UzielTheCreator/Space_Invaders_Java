package logica;

import personajes.Disparo;

import java.util.ArrayList;

public class DisparoManager {

    private ArrayList<Disparo> disparos;

    public DisparoManager(ArrayList<Disparo> disparos) {
        this.disparos = disparos;
    }

    public void actualizarJugador() {
        for (int i = 0; i < disparos.size(); i++) {
            Disparo d = disparos.get(i);
            d.actualizar();

            if (d.fueraDePantallaJugador()) {
                disparos.remove(i);
                i--;
            }
        }
    }

    public void actualizarEnemigos() {
        for (int i = 0; i < disparos.size(); i++) {
            Disparo d = disparos.get(i);
            d.actualizarEnemigo();

            if (d.fueraDePantallaEnemigo()) {
                disparos.remove(i);
                i--;
            }
        }
    }
}
