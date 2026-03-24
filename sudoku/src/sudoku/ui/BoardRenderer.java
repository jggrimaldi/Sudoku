package sudoku.ui;

import sudoku.model.Board;

public class BoardRenderer {

    private BoardRenderer() {}

    public static void render(Board board) {
        System.out.println("\n    1   2   3   4   5   6   7   8   9");
        System.out.println("  ╔═══╦═══╦═══╦═══╦═══╦═══╦═══╦═══╦═══╗");

        for (int i = 0; i < Board.SIZE; i++) {
            System.out.print((i + 1) + " ║");
            for (int j = 0; j < Board.SIZE; j++) {
                int val = board.getCell(i, j);

                if (val == 0) {
                    System.out.print("   ");
                } else if (board.isFixed(i, j)) {
                    System.out.print(" " + val + " ");
                } else {
                    System.out.print("(" + val + ")");
                }

                System.out.print(j == 2 || j == 5 || j == 8 ? "║" : "|");
            }
            System.out.println();

            if (i == 2 || i == 5) {
                System.out.println("  ╠═══╬═══╬═══╬═══╬═══╬═══╬═══╬═══╬═══╣");
            } else if (i < 8) {
                System.out.println("  ╠───┼───┼───╬───┼───┼───╬───┼───┼───╣");
            }
        }

        System.out.println("  ╚═══╩═══╩═══╩═══╩═══╩═══╩═══╩═══╩═══╝");
        System.out.println("  Legenda:  n  = fixo    (n) = inserido\n");
    }
}
