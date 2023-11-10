public class GameMap {
    private char[][] map;

    public GameMap() {
        // Initialise la carte avec des caractères par défaut (par exemple, '.' pour une case vide)
        map = new char[50][50];
        initializeMap();
    }

    private void initializeMap() {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                map[i][j] = '.';
            }
        }
    }

    public void displayMap() {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                System.out.print(map[i][j] + " ");
            }
            System.out.println(); // Nouvelle ligne après chaque ligne de la carte
        }
    }

    // Vous pouvez ajouter d'autres méthodes pour modifier la carte en fonction de l'action du joueur, etc.
    // Par exemple, une méthode pour placer un personnage sur la carte.
}
