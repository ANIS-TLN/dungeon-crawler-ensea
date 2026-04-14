package jeux;
import java.awt.Image;

// Il hérite de Sprite, c'est juste une image, mais avec une étiquette "Sortie"
public class ExitSprite extends Sprite {
    public ExitSprite(double x, double y, Image image, double width, double height) {
        super(x, y, image, width, height);
    }
}