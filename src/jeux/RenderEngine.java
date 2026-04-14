package jeux;

import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.Timer;
import java.io.File;
import javax.imageio.ImageIO;

public class RenderEngine extends JPanel implements Engine {
    
    // La liste de tous les éléments à dessiner à l'écran (des arbres, de l'herbe, le héros...)
    private ArrayList<Displayable> renderList;
 // --- NOUVELLES VARIABLES POUR LE MENU ET LE CHRONO ---
    public GameState state = GameState.MENU; // On commence sur le Menu !
    public long startTime = 0; // Pour calculer le chrono
    

    // Constructeur
    public RenderEngine() {
        this.renderList = new ArrayList<>();
    }

    // Setter pour remplacer toute la liste d'un coup (utile plus tard pour charger un niveau)
    public void setRenderList(ArrayList<Displayable> renderList) {
        this.renderList = renderList;
    }

    // Méthode pour ajouter un seul élément à la liste
    public void addToRenderList(Displayable displayable) {
        this.renderList.add(displayable);
    }

    // --- LE COEUR DE L'AFFICHAGE ---
    // Cette méthode 'paint' appartient à JPanel. C'est elle qui dessine vraiment sur l'écran.
    @Override
    public void paint(Graphics g) {
        super.paint(g); 

        // On récupère la taille exacte de la fenêtre à l'instant T
        int width = this.getWidth();
        int height = this.getHeight();

        if (state == GameState.MENU) {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, width, height); // S'adapte à tout l'écran !
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            // On centre un peu le texte mathématiquement
            g.drawString("DUNGEON CRAWLER", width/2 - 200, height/2 - 50);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Cliquez n'importe où pour jouer", width/2 - 140, height/2 + 50);
            
        } else if (state == GameState.PLAYING) {
            for (Displayable renderObject : renderList) {
                renderObject.draw(g);
            }
            long elapsedSeconds = (System.currentTimeMillis() - startTime) / 1000;
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Chrono : " + elapsedSeconds + " s", 10, 30);
            
        } else if (state == GameState.GAME_OVER) {
            g.setColor(Color.RED);
            g.fillRect(0, 0, width, height); 
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("GAME OVER", width/2 - 150, height/2 - 50);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Cliquez pour recommencer", width/2 - 120, height/2 + 50);
            
        } else if (state == GameState.WIN) {
            long elapsedSeconds = (System.currentTimeMillis() - startTime) / 1000;
            g.setColor(Color.GREEN);
            g.fillRect(0, 0, width, height);
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("VICTOIRE !", width/2 - 130, height/2 - 50);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Sortie trouvée en : " + elapsedSeconds + " s", width/2 - 120, height/2 + 10);
            g.drawString("Cliquez pour recommencer", width/2 - 120, height/2 + 70);
        }
    }
    // L'implémentation de notre interface Engine
    @Override
    public void update() {
        // Au lieu du System.out.println, on dit à la fenêtre : 
        // "Hé, rafraîchis l'écran stp !" -> Cela va déclencher la méthode paint() juste au-dessus.
        this.repaint(); 
    }
}