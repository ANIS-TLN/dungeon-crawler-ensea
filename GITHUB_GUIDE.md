# 📘 Guide : Mettre ton projet sur GitHub

## 🎯 Prérequis

1. Un compte GitHub (si tu n'en as pas : [github.com/signup](https://github.com/signup))
2. Git installé sur ton ordinateur
   - Pour vérifier : `git --version`
   - Si pas installé : [git-scm.com/downloads](https://git-scm.com/downloads)

## 📝 Étape 1 : Créer un nouveau dépôt sur GitHub

1. Va sur [github.com](https://github.com)
2. Clique sur le bouton **"+"** en haut à droite → **"New repository"**
3. Remplis les informations :
   - **Repository name** : `dungeon-crawler-ensea` (ou le nom que tu veux)
   - **Description** : "Un jeu de labyrinthe 2D en Java - Projet ENSEA"
   - **Public** ou **Private** : à toi de choisir
   - ⚠️ **NE COCHE PAS** "Initialize with README" (on en a déjà un !)
4. Clique sur **"Create repository"**

## 💻 Étape 2 : Initialiser Git dans ton projet

Ouvre un terminal dans le dossier de ton projet (`Ensea_projet/`) et tape :

```bash
# Initialiser git
git init

# Ajouter tous les fichiers (sauf ceux dans .gitignore)
git add .

# Vérifier ce qui va être commité (facultatif)
git status

# Faire ton premier commit
git commit -m "Initial commit - Dungeon Crawler game"
```

## 🔗 Étape 3 : Lier ton projet local à GitHub

GitHub va te montrer des commandes après avoir créé le repo. Utilise celles de la section **"push an existing repository"** :

```bash
# Ajouter le lien vers ton dépôt GitHub
# Remplace USERNAME et REPO_NAME par tes vraies valeurs !
git remote add origin https://github.com/USERNAME/REPO_NAME.git

# Renommer la branche principale en 'main' (standard GitHub)
git branch -M main

# Envoyer ton code sur GitHub
git push -u origin main
```

**Exemple concret :**
```bash
git remote add origin https://github.com/anis/dungeon-crawler-ensea.git
git branch -M main
git push -u origin main
```

## 🎉 C'est fait !

Ton projet est maintenant sur GitHub ! Va sur ta page GitHub, actualise, et tu verras :
- Tous tes fichiers
- Le README qui s'affiche automatiquement
- L'historique des commits

## 🔄 Pour les modifications futures

Chaque fois que tu modifies ton code et veux l'envoyer sur GitHub :

```bash
# Voir les fichiers modifiés
git status

# Ajouter les modifications
git add .

# Faire un commit avec un message descriptif
git commit -m "Description de ce que tu as fait"

# Envoyer sur GitHub
git push
```

## 💡 Astuces

### Vérifier que ton projet fonctionne
Avant de push, teste :
```bash
make clean  # Nettoie les anciens .class
make run    # Compile et lance le jeu
```

### Voir l'historique des commits
```bash
git log --oneline
```

### Annuler des modifications pas encore commitées
```bash
git checkout -- nom_du_fichier.java
```

### Créer une nouvelle branche pour tester
```bash
git checkout -b nouvelle-feature
# Fais tes modifs
git add .
git commit -m "Ajout de nouvelle feature"
git push -u origin nouvelle-feature
```

## ❓ Problèmes courants

### "Permission denied" lors du push
→ Configure ton authentification GitHub :
- Soit avec SSH : [docs.github.com/en/authentication](https://docs.github.com/en/authentication/connecting-to-github-with-ssh)
- Soit avec un Personal Access Token : [docs.github.com/en/authentication/keeping-your-account-and-data-secure/creating-a-personal-access-token](https://docs.github.com/en/authentication/keeping-your-account-and-data-secure/creating-a-personal-access-token)

### "fatal: not a git repository"
→ Tu n'es pas dans le bon dossier. Utilise `cd` pour aller dans `Ensea_projet/`

### Les fichiers .class apparaissent dans git
→ Supprime-les du cache git :
```bash
git rm -r --cached bin/
git commit -m "Remove compiled files"
git push
```

## 📚 Ressources utiles

- [Guide Git en français](https://git-scm.com/book/fr/v2)
- [GitHub Docs](https://docs.github.com/fr)
- [Markdown Guide](https://www.markdownguide.org/) (pour éditer le README)

## 🎓 Bonus : Améliorer ton README

Ajoute un badge pour montrer que ton projet utilise Java :

```markdown
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
```

Ajoute des captures d'écran de ton jeu dans le README pour le rendre plus attractif !
