public class Grid {
    private Cell[][] cells;
    private int rows;
    private int columns;

    public Grid(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        cells = new Cell[rows][columns];
        // Initialisez les cellules de la grille
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public Cell getCell(int row, int column) {
        return cells[row][column];
    }

    // Autres méthodes et attributs de la grille
}

