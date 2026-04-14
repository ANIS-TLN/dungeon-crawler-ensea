# 🎮 Dungeon Crawler - ENSEA Project

Un jeu de labyrinthe 2D développé en Java où le joueur doit atteindre la sortie en évitant les pièges avant la fin du chrono !

## 📋 Description

Ce projet est un dungeon crawler simple avec :
- Un héros contrôlable au clavier
- Des obstacles (murs, arbres, rochers)
- Des pièges à éviter
- Une porte de sortie à atteindre
- Un système de chronomètre (15 secondes pour finir le niveau)
- Écrans de menu, victoire et défaite

## 🎯 Fonctionnalités

- **Moteur de rendu** : Affichage 2D avec sprites
- **Moteur physique** : Gestion des collisions avec les murs
- **Moteur de jeu** : Contrôle du personnage avec les flèches du clavier
- **États de jeu** : Menu, Jeu en cours, Victoire, Game Over
- **Niveaux** : Chargement de niveaux depuis fichiers texte

## 🛠️ Prérequis

- Java JDK 8 ou supérieur
- Un terminal ou IDE Java (Eclipse, IntelliJ, VS Code...)

## 🚀 Installation et Compilation

### Méthode 1 : Avec le Makefile (Linux/Mac)

```bash
# Compiler le projet
make

# Exécuter le jeu
make run

# Nettoyer les fichiers compilés
make clean
```

### Méthode 2 : Compilation manuelle

```bash
# Compiler
javac -d bin src/jeux/*.java

# Exécuter
java -cp bin jeux.Main
```

### Méthode 3 : Depuis un IDE

1. Importer le projet dans votre IDE
2. Configurer le classpath pour pointer vers `src/`
3. Exécuter la classe `jeux.Main`

## 🎮 Comment jouer

1. Lance le jeu
2. Clique n'importe où pour commencer
3. Utilise les **flèches directionnelles** pour déplacer ton héros
4. Atteins la **porte de sortie** avant la fin du chrono
5. Évite les **pièges** (sinon c'est game over!)

## 📁 Structure du projet

```
Ensea_projet/
├── src/jeux/           # Code source Java
│   ├── Main.java       # Point d'entrée du jeu
│   ├── RenderEngine.java
│   ├── GameEngine.java
│   ├── PhysicEngine.java
│   ├── DynamicSprite.java
│   ├── Playground.java
│   └── ...
├── bin/jeux/           # Fichiers compilés (.class)
├── img/                # Sprites et ressources graphiques
│   ├── heroTileSheetLowRes.png
│   ├── tileSet.png
│   ├── trap.png
│   └── ...
├── data/               # Fichiers de données
│   ├── level1.txt      # Niveau 1
│   └── diagrame de classe.png
├── README.md
├── .gitignore
└── Makefile
```

## 🏗️ Architecture

Le jeu utilise une architecture multi-moteurs :
- **RenderEngine** : Gère l'affichage et les états du jeu
- **GameEngine** : Gère les entrées clavier
- **PhysicEngine** : Gère les collisions et déplacements

## 🎨 Assets

Les sprites incluent :
- Personnage joueur (hero)
- Décors (herbe, rochers, arbres)
- Pièges
- Porte de sortie

## 📝 Auteur

Projet développé dans le cadre du cursus ENSEA - Informatique

## 📄 Licence

Projet académique - ENSEA 2024
