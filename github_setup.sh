#!/bin/bash
# 🚀 Script de mise en ligne sur GitHub
# 
# ⚠️ AVANT D'EXÉCUTER CE SCRIPT :
# 1. Crée ton dépôt sur GitHub (sans README)
# 2. Remplace USERNAME et REPO_NAME ci-dessous par tes vraies valeurs
# 3. Rends ce fichier exécutable : chmod +x github_setup.sh
# 4. Exécute : ./github_setup.sh

# ===== CONFIGURATION =====
# ⚠️ MODIFIE CES LIGNES AVEC TES VRAIES INFORMATIONS !
GITHUB_USERNAME="ton_username"
REPO_NAME="dungeon-crawler-ensea"

# ===== NE MODIFIE PAS EN-DESSOUS =====

echo "🎮 Préparation du projet Dungeon Crawler pour GitHub..."

# Vérifier qu'on est dans le bon dossier
if [ ! -f "src/jeux/Main.java" ]; then
    echo "❌ Erreur : Tu n'es pas dans le dossier Ensea_projet !"
    exit 1
fi

# Vérifier que Git est installé
if ! command -v git &> /dev/null; then
    echo "❌ Git n'est pas installé. Installe-le d'abord !"
    exit 1
fi

# Vérifier que l'utilisateur a modifié le script
if [ "$GITHUB_USERNAME" = "ton_username" ]; then
    echo "❌ Tu dois d'abord modifier GITHUB_USERNAME et REPO_NAME dans ce script !"
    exit 1
fi

echo "📦 Initialisation de Git..."
git init

echo "➕ Ajout des fichiers..."
git add .

echo "💾 Premier commit..."
git commit -m "Initial commit - Dungeon Crawler ENSEA"

echo "🔗 Connexion à GitHub..."
git remote add origin "https://github.com/$GITHUB_USERNAME/$REPO_NAME.git"

echo "🌿 Création de la branche main..."
git branch -M main

echo "🚀 Envoi sur GitHub..."
git push -u origin main

echo ""
echo "✅ Terminé ! Ton projet est maintenant sur GitHub :"
echo "   👉 https://github.com/$GITHUB_USERNAME/$REPO_NAME"
