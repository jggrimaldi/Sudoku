package sudoku.service;

import sudoku.model.Board;
import sudoku.model.GameStatus;
import sudoku.util.PuzzleProvider;
import sudoku.util.Validator;

public class GameService {

    private Board board;
    private boolean started = false;

    // ── 1. Iniciar novo jogo ──────────────────────────────────────────────────
    public Board startNewGame() {
        board   = new Board(PuzzleProvider.getDefaultPuzzle());
        started = true;
        return board;
    }

    // ── 2. Colocar número ────────────────────────────────────────────────────
    public void placeNumber(int num, int row, int col) {
        ensureStarted();
        if (!Validator.isValidIndex(row, col))
            throw new IllegalArgumentException("Índices fora do intervalo (1-9).");
        if (!Validator.isValidNumber(num))
            throw new IllegalArgumentException("Número inválido. Use valores de 1 a 9.");
        if (board.isFixed(row, col))
            throw new IllegalStateException("Esta célula é fixa e não pode ser alterada.");
        if (!board.isEmpty(row, col))
            throw new IllegalStateException("Já existe um número nesta posição. Remova-o primeiro.");

        board.setCell(row, col, num);
    }

    // ── 3. Remover número ────────────────────────────────────────────────────
    public int removeNumber(int row, int col) {
        ensureStarted();
        if (!Validator.isValidIndex(row, col))
            throw new IllegalArgumentException("Índices fora do intervalo (1-9).");
        if (board.isFixed(row, col))
            throw new IllegalStateException("Esta célula é fixa e não pode ser removida.");
        if (board.isEmpty(row, col))
            throw new IllegalStateException("Não há número nesta posição.");

        int removed = board.getCell(row, col);
        board.clearCell(row, col);
        return removed;
    }

    // ── 4. Verificar / 5. Status ─────────────────────────────────────────────
    public GameStatus getStatus() {
        if (!started) return GameStatus.NOT_STARTED;
        if (!board.isFullyFilled()) return GameStatus.INCOMPLETE;
        return Validator.isBoardValid(board) ? GameStatus.COMPLETE_VALID : GameStatus.COMPLETE_INVALID;
    }

    // ── 6. Limpar ────────────────────────────────────────────────────────────
    public Board resetBoard() {
        ensureStarted();
        board.reset();
        return board;
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    public Board getBoard()      { return board; }
    public boolean isStarted()   { return started; }

    private void ensureStarted() {
        if (!started)
            throw new IllegalStateException("Nenhum jogo iniciado. Use a opção 1.");
    }
}
