# Tower Defense en Java (Swing)

Jeu de tower defense en Java avec l'interface graphique Swing, réalisé en équipe de trois à Epitech (MSc Pro, T-JAV-501, novembre 2023).

## Contenu du jeu

- Tours à placer sur la carte (Bulbasaur, Charmender, Squirtle) et ennemis qui suivent un chemin (Team Rocket).
- Vagues d'ennemis, pièces, barre d'actions et informations de vague à l'écran.
- Éditeur de carte, sauvegarde et chargement, menu, réglages, musique.

## Organisation du code (`src/`)

| Paquet | Rôle |
|---|---|
| `main` | boucle de jeu, écran, états, rendu |
| `sequence` | écrans : menu, partie, éditeur de carte, réglages, fin de partie |
| `Tower`, `Monsters` | tours et ennemis |
| `Controler`, `Events` | contrôleurs (tours, monstres, vagues) |
| `Save` | constantes, chargement et sauvegarde, musique, utilitaires |
| `inputs`, `ui` | clavier, souris, boutons et barres |

## Ma contribution (Zeyu HOU)

28 des 101 commits : classe `Wave` et contrôleur de vagues, affichage des informations de vague, gestion des pièces, mise à jour de la carte.

## Lancer le jeu

Ouvrir le dossier `src/` dans un IDE Java (IntelliJ IDEA) et exécuter `main.Game`.
