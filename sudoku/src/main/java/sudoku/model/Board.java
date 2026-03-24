package sudoku.model;

/**
 * Representa o tabuleiro do Sudoku.
 * Mantém o estado dos números fixos (do puzzle) e os inseridos pelo jogador.
 */
public class Board {

    public static final int SIZE = 9;

    private final int[][] fixedCells;
    private final int[][] currentCells;

    public Board(int[][] puzzle) {
        this.fixedCells  = new int[SIZE][SIZE];
        this.currentCells = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                fixedCells[i][j]   = puzzle[i][j];
                currentCells[i][j] = puzzle[i][j];
            }
        }
    }

    public int getFixed(int row, int col) {
        return fixedCells[row][col];
    }

    public int getCurrent(int row, int col) {
        return currentCells[row][col];
    }

    public void setValue(int row, int col, int value) {
        currentCells[row][col] = value;
    }

    public boolean isFixed(int row, int col) {
        return fixedCells[row][col] != 0;
    }

    /** Reseta apenas as células inseridas pelo jogador, preservando as fixas. */
    public void resetPlayerCells() {
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                currentCells[i][j] = fixedCells[i][j];
    }

    public int countEmpty() {
        int count = 0;
        for (int[] row : currentCells)
            for (int v : row)
                if (v == 0) count++;
        return count;
    }

    public boolean isFull() {
        return countEmpty() == 0;
    }

    public int[][] getCurrentCells() {
        return currentCells;
    }
}
