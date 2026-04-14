package jeux;

//Attention, c'est un "enum", pas une "class"
public enum Direction {
 
 NORTH(2), SOUTH(0), EAST(3), WEST(1); // On associe chaque direction à son numéro de ligne

 private int frameLineNumber; // L'attribut qui va stocker le numéro (0, 1, 2 ou 3)

 // Le constructeur de l'enum
 Direction(int frameLineNumber) {
     this.frameLineNumber = frameLineNumber;
 }

 // Le getter pour récupérer la ligne quand on devra dessiner le Héros
 public int getFrameLineNumber() {
     return frameLineNumber;
 }
}
