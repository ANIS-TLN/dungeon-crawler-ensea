package jeux;

import java.awt.Image;

// Il hérite de Sprite, donc il récupère automatiquement x, y, image, et la méthode draw() !
public class SolidSprite extends Sprite {

    // Le constructeur fait juste passer les informations au parent (Sprite) grâce à "super"
    public SolidSprite(double x, double y, Image image, double width, double height) {
        super(x, y, image, width, height);
    }
    
    // Et c'est tout ! Pas besoin de recoder draw(), l'héritage s'en charge.
}