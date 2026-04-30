package personajes;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Enemigos extends Personaje {

    private static BufferedImage spriteSheet;

    public Enemigos(int x, int y, int col) {
        super(x, y, 40, 40, 5);

        try {
            if (spriteSheet == null) spriteSheet = ImageIO.read(getClass().getResource("/enemigos.png"));


            switch (col) {
                case 0: imagen = spriteSheet.getSubimage(0, 0, 125, 120); break;
                case 1: imagen = spriteSheet.getSubimage(120 + 10, 0, 110, 120); break;
                case 2: imagen = spriteSheet.getSubimage(240 + 5, 0, 110, 120); break;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean colision(Personaje p) { return this.getBounds().intersects(p.getBounds()); }
}