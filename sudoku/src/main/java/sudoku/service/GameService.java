package sudoku.service;

import sudoku.model.Board;
import sudoku.model.GameStatus;
import sudoku.util.PuzzleProvider;

/**
 * Orquestra as ações do jogo: iniciar, inserir, remover, limpar e verificar.
 */
public class GameService {

    private Board board;
    private boolean started = false;

    public void startNewGame() {
        board   = new Board(PuzzleProvider.getDefaultPuzzle());
        started = true;
    }

    public Board getBoard() {
        return board;
    }

    public boolean isStarted() {
        return started;
    }

    /**
     * Insere um número no tabuleiro.
     * @return mensagem de resultado
     */
    public String placeNumber(int row, int col, int value) {
        if (!started)             return "⚠️  Inicie um jogo primeiro (opção 1).";
        if (!isIndexValid(row, col)) return "❌ Índices fora do intervalo (1-9).";
        if (value < 1 || value > 9)  return "❌ Número inválido. Use valores entre 1 e 9.";
        if (board.isFixed(row, col)) return "❌ Esta célula é fixa e não pode ser alterada.";
        if (board.getCurrent(row, col) != 0)
            return "❌ Já existe um número nesta posição. Remova-o primeiro.";

        board.setValue(row, col, value);
        return "✅ Número " + value + " colocado em [linha=" + (row + 1) + ", coluna=" + (col + 1) + "].";
    }

    /**
     * Remove um número do tabuleiro.
     * @return mensagem de resultado
     */
    public String removeNumber(int row, int col) {
        if (!started)             return "⚠️  Inicie um jogo primeiro (opção 1).";
        if (!isIndexValid(row, col)) return "❌ Índices fora do intervalo (1-9).";
        if (board.isFixed(row, col)) return "❌ Esta célula é fixa e não pode ser removida.";
        if (board.getCurrent(row, col) == 0)
            return "⚠️  Não há número nesta posição.";

        int removed = board.getCurrent(row, col);
        board.setValue(row, col, 0);
        return "✅ Número " + removed + " removido de [linha=" + (row + 1) + ", coluna=" + (col + 1) + "].";
    }

    /** Limpa as células do jogador, mantendo as fixas. */
    public String clearPlayerCells() {
        if (!started) return "⚠️  Inicie um jogo primeiro (opção 1).";
        board.resetPlayerCells();
        return "🧹 Jogo limpo! Apenas os números fixos foram mantidos.";
    }

    /** Retorna o status atual do jogo. */
    public GameStatus getStatus() {
        if (!started)          return GameStatus.NOT_STARTED;
        if (!board.isFull())   return GameStatus.INCOMPLETE;
        if (SudokuValidator.isValid(board)) return GameStatus.COMPLETE;
        return GameStatus.COMPLETE_WITH_ERRORS;
    }

    private boolean isIndexValid(int row, int col) {
        return row >= 0 && row < Board.SIZE && col >= 0 && col < Board.SIZE;
    }
}
