package jeux;

import javax.swing.JFrame;
import javax.swing.Timer;

import java.awt.geom.Rectangle2D;
import java.io.File;
import javax.imageio.ImageIO;

public class Main {

    JFrame displayZoneFrame;
    RenderEngine renderEngine;
    GameEngine gameEngine;
    PhysicEngine physicEngine;

    public Main() throws Exception {
        displayZoneFrame = new JFrame("Dungeon Crawler");
        displayZoneFrame.setSize(800, 800);
        displayZoneFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 1. Initialisation des moteurs
        renderEngine = new RenderEngine();
        physicEngine = new PhysicEngine();

        // 2. Création du Héros
        DynamicSprite hero = new DynamicSprite(64, 504,
                ImageIO.read(new File("./img/heroTileSheetLowRes.png")), 48, 50);

        gameEngine = new GameEngine(hero);

        // 3. Chargement du niveau depuis le fichier texte
        Playground level = new Playground("./data/level1.txt");

        // --- L'ÉTAPE 4 QUI MANQUAIT EST ICI ! ---
        // On donne le décor et le héros au peintre pour qu'il les dessine
        renderEngine.setRenderList(level.getSpriteList());
        renderEngine.addToRenderList(hero);
        
        // On donne les murs et le héros au gardien pour les collisions
        physicEngine.setEnvironment(level.getSolidSpriteList());
        physicEngine.addToMovingSpriteList(hero);
        // ----------------------------------------

        // 5. CRÉATION DES TIMERS SÉCURISÉS
        Timer renderTimer = new Timer(50, (time) -> renderEngine.update());
        Timer gameTimer = new Timer(50, (time) -> gameEngine.update());
        
        // Le Moteur physique ne doit tourner QUE si on est en train de jouer !
        Timer physicTimer = new Timer(50, (time) -> {
            if (renderEngine.state == GameState.PLAYING) {
                physicEngine.update();
                
                long elapsedSeconds = (System.currentTimeMillis() - renderEngine.startTime) / 1000;
                
                // --- CONDITION DE DEFAITE TEMPORAIRE ---
                if (elapsedSeconds > 15) { 
                    renderEngine.state = GameState.GAME_OVER;
                }
                

                Rectangle2D.Double heroBox = new Rectangle2D.Double(hero.x, hero.y, 48, 50);
                
                // On cherche la porte dans le niveau
                for (Displayable d : level.getSpriteList()) {
                    if (d instanceof ExitSprite) {
                        ExitSprite exit = (ExitSprite) d;
                        Rectangle2D.Double exitBox = new Rectangle2D.Double(exit.x, exit.y, 64, 64);
                        
                        // Si le héros touche la porte -> ON GAGNE !
                        if (heroBox.intersects(exitBox)) {
                            renderEngine.state = GameState.WIN;
                        }
                    }
                    if (d instanceof TrapSprite) {
                        TrapSprite trap = (TrapSprite) d;
                        // On réduit un peu la hitbox du piège (ex: 40x40 au lieu de 64x64) 
                        // pour être gentil et ne pas mourir en le frôlant
                        Rectangle2D.Double trapBox = new Rectangle2D.Double(trap.x + 12, trap.y + 12, 40, 40);
                        if (heroBox.intersects(trapBox)) {
                            renderEngine.state = GameState.GAME_OVER;
                        }
                    } 
                }
            }
        });

        renderTimer.start();
        gameTimer.start();
        physicTimer.start();

        // 6. GESTION DU CLIC POUR QUITTER LE MENU TITRE
     // 6. GESTION DU CLIC (MENU ET RESTART)
        displayZoneFrame.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                
                // Si on est dans le Menu principal
                if (renderEngine.state == GameState.MENU) {
                    renderEngine.state = GameState.PLAYING;
                    renderEngine.startTime = System.currentTimeMillis(); 
                } 
                // Si on a gagné ou perdu, on recommence !
                else if (renderEngine.state == GameState.GAME_OVER || renderEngine.state == GameState.WIN) {

                    hero.x = 64;
                    hero.y = 64;
                    
                    // 2. On remet le chrono à zéro
                    renderEngine.startTime = System.currentTimeMillis();
                    
                    // 3. On relance le jeu
                    renderEngine.state = GameState.PLAYING;
                }
            }
        });

        // 7. Affichage
        displayZoneFrame.getContentPane().add(renderEngine);
        displayZoneFrame.addKeyListener(gameEngine);
        displayZoneFrame.setVisible(true);
    }
    
    public static void main(String[] args) throws Exception {
        new Main();
    }
}