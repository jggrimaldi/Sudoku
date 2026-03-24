package sudoku.util;

import sudoku.model.Board;

public class Validator {

    private Validator() {}

    public static boolean isBoardValid(Board board) {
        int[][] cells = board.getCurrentCells();
        int size = Board.SIZE;

        // Linhas
        for (int i = 0; i < size; i++)
            if (!hasNoDuplicates(cells[i])) return false;

        // Colunas
        for (int j = 0; j < size; j++) {
            int[] col = new int[size];
            for (int i = 0; i < size; i++) col[i] = cells[i][j];
            if (!hasNoDuplicates(col)) return false;
        }

        // Blocos 3×3
        for (int br = 0; br < 3; br++) {
            for (int bc = 0; bc < 3; bc++) {
                int[] block = new int[size];
                int idx = 0;
                for (int i = 0; i < 3; i++)
                    for (int j = 0; j < 3; j++)
                        block[idx++] = cells[br * 3 + i][bc * 3 + j];
                if (!hasNoDuplicates(block)) return false;
            }
        }
        return true;
    }

    private static boolean hasNoDuplicates(int[] values) {
        boolean[] seen = new boolean[Board.SIZE + 1];
        for (int v : values) {
            if (v == 0) continue;
            if (seen[v]) return false;
            seen[v] = true;
        }
        return true;
    }

    public static boolean isValidIndex(int row, int col) {
        return row >= 0 && row < Board.SIZE && col >= 0 && col < Board.SIZE;
    }

    public static boolean isValidNumber(int num) {
        return num >= 1 && num <= 9;
    }
}
