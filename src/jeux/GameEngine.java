package jeux;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

// Il implémente Engine (notre boucle) ET KeyListener (pour lire le clavier)
public class GameEngine implements Engine, KeyListener {

    // Le cerveau a besoin de savoir qui il contrôle : le héros !
    private final DynamicSprite hero;

    // Constructeur
    public GameEngine(DynamicSprite hero) {
        this.hero = hero;
    }

    // --- LE CONTRAT KEYLISTENER ---
    
    // Cette méthode se déclenche EXACTEMENT quand on enfonce une touche
    @Override
    public void keyPressed(KeyEvent e) {
        // e.getKeyCode() nous donne le code de la touche pressée
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:    // Flèche du haut
                hero.setDirection(Direction.NORTH);
                break;
            case KeyEvent.VK_DOWN:  // Flèche du bas
                hero.setDirection(Direction.SOUTH);
                break;
            case KeyEvent.VK_LEFT:  // Flèche de gauche
                hero.setDirection(Direction.WEST);
                break;
            case KeyEvent.VK_RIGHT: // Flèche de droite
                hero.setDirection(Direction.EAST);
                break;
        }
    }

    // Ces deux méthodes font partie du contrat KeyListener, 
    // on est obligé de les écrire même si on ne s'en sert pas ici.
    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}

    // --- LE CONTRAT ENGINE ---
    
    @Override
    public void update() {
        // Comme le dit votre TD, cette méthode reste vide pour le moment.
        // Dans un gros jeu, c'est ici qu'on gèrerait les menus, le Game Over, etc.
    }
}
