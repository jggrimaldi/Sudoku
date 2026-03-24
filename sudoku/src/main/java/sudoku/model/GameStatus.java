package sudoku.model;

/**
 * Representa os possíveis estados de um jogo de Sudoku.
 */
public enum GameStatus {
    NOT_STARTED("Não iniciado"),
    INCOMPLETE("Incompleto"),
    COMPLETE_WITH_ERRORS("Completo com erros"),
    COMPLETE("Completo ✅");

    private final String label;

    GameStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
