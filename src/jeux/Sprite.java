package jeux;

import java.awt.Graphics;
import java.awt.Image;

public class Sprite implements Displayable {
    
    // Attributs protégés (car le Héros héritera de cette classe plus tard)
    protected double x;
    protected double y;
    protected double width;
    protected double height;
    protected Image image;

    // Constructeur
    public Sprite(double x, double y, Image image, double width, double height) {
        this.x = x;
        this.y = y;
        this.image = image;
        this.width = width;
        this.height = height;
    }

    // On respecte le contrat Displayable : on code comment se dessiner !
    @Override
    public void draw(Graphics g) {
        // Le pinceau "g" dessine l'image aux coordonnées x et y.
        // On met (int) devant x et y car l'écran marche avec des pixels entiers, pas des nombres à virgule.
        g.drawImage(this.image, (int) x, (int) y, null);
    }
}