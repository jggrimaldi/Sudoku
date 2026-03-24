package sudoku.model;

public enum GameStatus {
    NOT_STARTED("Não iniciado"),
    INCOMPLETE("Incompleto"),
    COMPLETE_VALID("Completo ✅"),
    COMPLETE_INVALID("Completo com erros ❌");

    private final String label;

    GameStatus(String label) { this.label = label; }

    @Override
    public String toString() { return label; }
}
