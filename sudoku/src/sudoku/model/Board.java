package sudoku.model;

public class Board {

    public static final int SIZE = 9;

    private final int[][] fixedCells;
    private final int[][] currentCells;

    public Board(int[][] puzzle) {
        this.fixedCells  = new int[SIZE][SIZE];
        this.currentCells = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++) {
                fixedCells[i][j]   = puzzle[i][j];
                currentCells[i][j] = puzzle[i][j];
            }
    }

    public int getCell(int row, int col)       { return currentCells[row][col]; }
    public boolean isFixed(int row, int col)   { return fixedCells[row][col] != 0; }
    public boolean isEmpty(int row, int col)   { return currentCells[row][col] == 0; }

    public void setCell(int row, int col, int value) { currentCells[row][col] = value; }
    public void clearCell(int row, int col)          { currentCells[row][col] = 0; }

    public void reset() {
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                currentCells[i][j] = fixedCells[i][j];
    }

    public int countEmpty() {
        int count = 0;
        for (int[] row : currentCells)
            for (int val : row)
                if (val == 0) count++;
        return count;
    }

    public boolean isFullyFilled() { return countEmpty() == 0; }

    public int[][] getCurrentCells() { return currentCells; }
}
