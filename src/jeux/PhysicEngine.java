package jeux;

import java.util.ArrayList;

//Le moteur physique a aussi le contrat Engine (pour le Timer)
public class PhysicEngine implements Engine {

 // La liste des objets qui bougent (notre héros)
 private ArrayList<DynamicSprite> movingSpriteList;
 
 // La liste du décor (pour calculer les collisions)
 private ArrayList<Sprite> environment;

 public PhysicEngine() {
     this.movingSpriteList = new ArrayList<>();
     this.environment = new ArrayList<>();
 }

 public void addToMovingSpriteList(DynamicSprite sprite) {
     this.movingSpriteList.add(sprite);
 }

 public void setEnvironment(ArrayList<Sprite> environment) {
     this.environment = environment;
 }

 @Override
 public void update() {
     // Toutes les 50ms, on dit à chaque personnage : "Essaie d'avancer !"
     for (DynamicSprite dynamicSprite : movingSpriteList) {
         dynamicSprite.moveIfPossible(environment);
     }
 }
}