# Variables
JAVAC = javac
JAVA = java
SRC_DIR = src
BIN_DIR = bin
MAIN_CLASS = jeux.Main

# Trouver tous les fichiers .java dans src/jeux
SOURCES = $(wildcard $(SRC_DIR)/jeux/*.java)

# Couleurs pour les messages
GREEN = \033[0;32m
BLUE = \033[0;34m
NC = \033[0m # No Color

.PHONY: all compile run clean help

# Cible par défaut
all: compile

# Compiler tous les fichiers Java
compile:
	@echo "$(BLUE)📦 Compilation du projet...$(NC)"
	@mkdir -p $(BIN_DIR)
	@$(JAVAC) -d $(BIN_DIR) $(SOURCES)
	@echo "$(GREEN)✅ Compilation réussie !$(NC)"

# Exécuter le jeu
run: compile
	@echo "$(BLUE)🎮 Lancement du jeu...$(NC)"
	@$(JAVA) -cp $(BIN_DIR) $(MAIN_CLASS)

# Nettoyer les fichiers compilés
clean:
	@echo "$(BLUE)🧹 Nettoyage des fichiers compilés...$(NC)"
	@rm -rf $(BIN_DIR)/jeux/*.class
	@echo "$(GREEN)✅ Nettoyage terminé !$(NC)"

# Afficher l'aide
help:
	@echo "$(BLUE)📖 Commandes disponibles :$(NC)"
	@echo "  make          - Compiler le projet"
	@echo "  make compile  - Compiler le projet"
	@echo "  make run      - Compiler et exécuter le jeu"
	@echo "  make clean    - Supprimer les fichiers compilés"
	@echo "  make help     - Afficher cette aide"
