package personajes;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Nave extends Personaje{

    public Nave(int x, int y) {
        super(x, y, 50, 50, 8);

        try {
            imagen = ImageIO.read(getClass().getResource("/nave.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}