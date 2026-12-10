# Jeu d'Échecs (Java)

Application Java de jeu d'échecs structurée autour d'un contrôleur central (`Controleur`), d'un package métier (`chess.metier`) et de ressources externes (niveaux et sprites graphiques).

## Fonctionnalités

- **Niveaux prédéfinis** : chargement de niveaux depuis des fichiers `.txt` (`niveau-3.txt` à `niveau60.txt`).
- **Pièces et déplacements** : classes dédiées (`Piece`, `Deplacement`, `Pion`, `Tour`, `Chevalier`, `Fou`, `Queen`, `King`) et gestion du plateau (`Plateau`).
- **Ressources visuelles** : sprites des pièces (`pion.gif`, `tour.gif`, `cavalier.gif`, `fou.gif`, `reine.gif`, `roi.gif`, `vide52.gif`) et thèmes de plateau (`plateaubleu.gif`, `plateaurouge.gif`, `plateauvert.gif`, `plateauviolet.gif`).

## Structure du projet

```text
jeu_echec/
├── compile.list
├── ReadMe.txt
├── chess/
│   ├── Controleur.java
│   └── metier/
│       ├── Chevalier.java
│       ├── Deplacement.java
│       ├── Fou.java
│       ├── King.java
│       ├── Piece.java
│       ├── Pion.java
│       ├── Plateau.java
│       ├── Queen.java
│       └── Tour.java
└── class/
    ├── chess/
    ├── images/
    └── niveaux/
