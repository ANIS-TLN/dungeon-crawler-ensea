package jeux;

import java.awt.Graphics;

public interface Displayable {
    // La méthode abstraite que tout le monde devra coder.
    // "Graphics g", c'est le pinceau magique fourni par Java pour dessiner.
    void draw(Graphics g); 
}