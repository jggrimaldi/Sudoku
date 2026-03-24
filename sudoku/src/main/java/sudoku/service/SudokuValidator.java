package sudoku.service;

import sudoku.model.Board;

/**
 * Responsável por validar as regras do Sudoku:
 * unicidade por linha, coluna e bloco 3×3.
 */
public class SudokuValidator {

    private SudokuValidator() {}

    public static boolean isValid(Board board) {
        return checkRows(board) && checkColumns(board) && checkBlocks(board);
    }

    private static boolean checkRows(Board board) {
        for (int i = 0; i < Board.SIZE; i++) {
            boolean[] seen = new boolean[10];
            for (int j = 0; j < Board.SIZE; j++) {
                int v = board.getCurrent(i, j);
                if (v != 0) {
                    if (seen[v]) return false;
                    seen[v] = true;
                }
            }
        }
        return true;
    }

    private static boolean checkColumns(Board board) {
        for (int j = 0; j < Board.SIZE; j++) {
            boolean[] seen = new boolean[10];
            for (int i = 0; i < Board.SIZE; i++) {
                int v = board.getCurrent(i, j);
                if (v != 0) {
                    if (seen[v]) return false;
                    seen[v] = true;
                }
            }
        }
        return true;
    }

    private static boolean checkBlocks(Board board) {
        for (int blockRow = 0; blockRow < 3; blockRow++) {
            for (int blockCol = 0; blockCol < 3; blockCol++) {
                boolean[] seen = new boolean[10];
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        int v = board.getCurrent(blockRow * 3 + i, blockCol * 3 + j);
                        if (v != 0) {
                            if (seen[v]) return false;
                            seen[v] = true;
                        }
                    }
                }
            }
        }
        return true;
    }
}
