package jeux;
import java.awt.Image;

// C'est un Sprite (on peut marcher dessus), mais il est mortel !
public class TrapSprite extends Sprite {
    public TrapSprite(double x, double y, Image image, double width, double height) {
        super(x, y, image, width, height);
    }
}