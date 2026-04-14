package jeux;


import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.awt.Graphics;
import java.awt.Image;

public class DynamicSprite extends SolidSprite {

    // --- Les nouveaux attributs du Héros ---
    private boolean isWalking = true;
    private double speed = 12;
    private final int spriteSheetNumberOfColumn = 10; // Il y a 10 images par ligne sur notre dessin
    private int timeBetweenFrame = 200; // 200 millisecondes entre chaque "pas"
    private Direction direction = Direction.EAST; // Par défaut, il regarde vers la droite

    // Constructeur
    public DynamicSprite(double x, double y, Image image, double width, double height) {
        super(x, y, image, width, height); // On passe les infos de base au parent
    }

    // Setter pour changer la direction plus tard avec le clavier
    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    // --- LA MAGIE DE L'ANIMATION ---
    @Override
    public void draw(Graphics g) {
        
        // 1. On calcule quelle image (index) on doit afficher en fonction de l'heure qu'il est.
        // C'est un peu de mathématiques : (Temps actuel / Temps par image) modulo (Nombre total d'images)
        // Le modulo (%) permet de revenir à 0 quand on arrive à 10. (0, 1, 2... 9, 0, 1...)
        int index = (int) (System.currentTimeMillis() / timeBetweenFrame) % spriteSheetNumberOfColumn;

        // 2. On regarde sur quelle ligne on doit piocher l'image (Nord=2, Sud=0, Est=3, Ouest=1)
        int attitude = direction.getFrameLineNumber();

        // 3. On utilise une version spéciale de drawImage qui permet de "découper" un bout de l'image source.
        // g.drawImage(image, destination_x1, destination_y1, destination_x2, destination_y2, 
        //                    source_x1, source_y1, source_x2, source_y2, null)
        g.drawImage(this.image, 
            (int) x, (int) y, (int) (x + width), (int) (y + height), // L'endroit où on dessine sur l'écran
            (int) (index * width), (int) (attitude * height),        // Le coin en haut à gauche de la découpe
            (int) ((index + 1) * width), (int) ((attitude + 1) * height), // Le coin en bas à droite de la découpe
            null
        );
    }
    
 // --- LE MOTEUR PHYSIQUE DU HEROS ---

    // 1. La méthode qui déplace vraiment les coordonnées X et Y
    private void move() {
        switch (direction) {
            case NORTH: this.y -= speed; break; // Vers le haut, on diminue Y
            case SOUTH: this.y += speed; break; // Vers le bas, on augmente Y
            case EAST:  this.x += speed; break; // Vers la droite, on augmente X
            case WEST:  this.x -= speed; break; // Vers la gauche, on diminue X
        }
    }

    // 2. Le radar à collisions (La Boîte Fantôme)
    private boolean isMovingPossible(ArrayList<Sprite> environment) {
        // On calcule où sera le héros au prochain pas (sans le bouger pour de vrai)
        Rectangle2D.Double movedHitBox = new Rectangle2D.Double();
        
        switch (direction) {
            case NORTH: movedHitBox.setRect(this.x, this.y - speed, this.width, this.height); break;
            case SOUTH: movedHitBox.setRect(this.x, this.y + speed, this.width, this.height); break;
            case EAST:  movedHitBox.setRect(this.x + speed, this.y, this.width, this.height); break;
            case WEST:  movedHitBox.setRect(this.x - speed, this.y, this.width, this.height); break;
        }

        // On parcourt tout le décor pour voir si on rentre dans un truc dur
        for (Sprite s : environment) {
            // Si l'objet est dur (SolidSprite) ET que ce n'est pas nous-même
            if ((s instanceof SolidSprite) && (s != this)) {
                // On crée la hitbox de l'obstacle
                Rectangle2D.Double obstacleHitBox = new Rectangle2D.Double(s.x, s.y, s.width, s.height);
                
                // Si notre boîte fantôme touche la boîte de l'obstacle -> Collision !
                if (movedHitBox.intersects(obstacleHitBox)) {
                    return false; // Mouvement interdit
                }
            }
        }
        return true; // La voie est libre !
    }

    // 3. Le chef d'orchestre : On avance UNIQUEMENT si c'est possible
    public void moveIfPossible(ArrayList<Sprite> environment) {
        if (isWalking && isMovingPossible(environment)) {
            move();
        }
    }
    
    
    
    
}