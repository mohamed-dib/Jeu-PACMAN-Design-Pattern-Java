# Pacman – Implémentation Java avec Design Patterns

Ce projet est une implémentation du jeu **Pacman** en **Java**, réalisée dans un
objectif pédagogique.  
Il met en œuvre plusieurs **design patterns** pour structurer le code, améliorer
la lisibilité, la maintenabilité et illustrer des concepts de conception logicielle.

Le jeu simule un environnement Pacman avec :
- un ou plusieurs Pacman,
- des fantômes avec différents comportements,
- plusieurs cartes (layouts),
- une interface graphique simple,
- une logique de jeu extensible.

---

## Objectifs du projet
- Appliquer les **design patterns** vus en cours dans un projet concret
- Séparer clairement :
  - la logique métier,
  - les comportements,
  - les états du jeu,
  - l’interface graphique
- Concevoir un code extensible (ajout de stratégies, d’agents, de règles)

---

## Design Patterns utilisés

### 1. **Strategy**
Utilisé pour définir les **comportements de déplacement** des agents (Pacman, fantômes).

Exemples :
- déplacement aléatoire
- fuite
- chasse
- comportement interactif

Cela permet de changer dynamiquement le comportement d’un agent sans modifier sa classe.

---

### 2. **Factory**
Utilisé pour centraliser la création des agents :
- Pacman
- Fantômes

Les classes Factory permettent :
- d’éviter l’instanciation directe (`new`)
- de simplifier l’ajout de nouveaux types d’agents

---

### 3. **Observer**
Utilisé pour la communication entre :
- le jeu (état interne)
- l’interface graphique

Quand l’état du jeu change, les observateurs sont notifiés automatiquement,
ce qui permet de mettre à jour l’affichage sans couplage fort.

---

### 4. **State**
Utilisé pour gérer les **différents états du jeu** :
- initial
- en cours
- pause
- fin

Chaque état est représenté par une classe spécifique, ce qui évite les
conditions complexes (`if / else`) et rend le code plus lisible.

---

## Architecture du projet

### Dossiers principaux

- `agent/`  
  Contient les classes représentant les agents du jeu :
  Pacman, fantômes, positions, types d’agents.

- `strategy/`  
  Implémente les différentes stratégies de déplacement des agents.

- `etatDesign/`  
  Gestion des états du jeu (State Pattern).

- `controller/`  
  Logique de contrôle du jeu (interaction entre modèle et vue).

- `vues/`  
  Interface graphique et composants d’affichage.

- `observateurDesign/`  
  Implémentation du pattern Observer.

- `layouts/`  
  Fichiers décrivant les cartes du jeu (`.lay`).

- `icons/`  
  Ressources graphiques (boutons, icônes).

---

## Compilation

Depuis la racine du projet :

```bash
javac *.java
