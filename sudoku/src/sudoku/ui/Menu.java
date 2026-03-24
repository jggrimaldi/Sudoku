package sudoku.ui;

import sudoku.model.Board;
import sudoku.model.GameStatus;
import sudoku.service.GameService;

import java.util.Scanner;

public class Menu {

    private final GameService service = new GameService();
    private final Scanner scanner     = new Scanner(System.in);

    public void run() {
        printWelcome();
        int option = 0;

        while (option != 7) {
            printMenu();
            System.out.print("Escolha uma opção: ");
            option = readInt();

            switch (option) {
                case 1 -> handleStart();
                case 2 -> handlePlace();
                case 3 -> handleRemove();
                case 4 -> handleVerify();
                case 5 -> handleStatus();
                case 6 -> handleClear();
                case 7 -> handleFinish();
                default -> System.out.println("❌ Opção inválida! Escolha entre 1 e 7.\n");
            }
        }

        scanner.close();
    }

    // ── Handlers ──────────────────────────────────────────────────────────────

    private void handleStart() {
        Board board = service.startNewGame();
        System.out.println("\n✅ Novo jogo iniciado!");
        BoardRenderer.render(board);
    }

    private void handlePlace() {
        try {
            System.out.print("Número a colocar (1-9): ");
            int num = readInt();
            System.out.print("Coluna (1-9): ");
            int col = readInt() - 1;
            System.out.print("Linha  (1-9): ");
            int row = readInt() - 1;

            service.placeNumber(num, row, col);
            System.out.println("✅ Número " + num + " colocado em [linha=" + (row+1) + ", col=" + (col+1) + "].");
            BoardRenderer.render(service.getBoard());
        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage() + "\n");
        }
    }

    private void handleRemove() {
        try {
            System.out.print("Coluna (1-9): ");
            int col = readInt() - 1;
            System.out.print("Linha  (1-9): ");
            int row = readInt() - 1;

            int removed = service.removeNumber(row, col);
            System.out.println("✅ Número " + removed + " removido de [linha=" + (row+1) + ", col=" + (col+1) + "].");
            BoardRenderer.render(service.getBoard());
        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage() + "\n");
        }
    }

    private void handleVerify() {
        if (!service.isStarted()) { System.out.println("⚠️  Inicie um jogo primeiro (opção 1).\n"); return; }
        System.out.println("\n📋 SITUAÇÃO ATUAL:");
        BoardRenderer.render(service.getBoard());

        GameStatus status = service.getStatus();
        switch (status) {
            case COMPLETE_VALID   -> System.out.println("🏆 Tabuleiro COMPLETO e CORRETO!\n");
            case COMPLETE_INVALID -> System.out.println("❌ Completo, mas com erros nas regras.\n");
            case INCOMPLETE       -> System.out.println("🔄 Ainda há células vazias.\n");
            default               -> {}
        }
    }

    private void handleStatus() {
        GameStatus status = service.getStatus();
        System.out.println("\n📊 STATUS DO JOGO:");
        System.out.println("   Estado : " + status);

        if (service.isStarted()) {
            Board b = service.getBoard();
            System.out.println("   Preenchidas : " + (81 - b.countEmpty()) + "/81");
            System.out.println("   Vazias       : " + b.countEmpty());
        }
        System.out.println();
    }

    private void handleClear() {
        try {
            Board board = service.resetBoard();
            System.out.println("🧹 Jogo limpo! Apenas os números fixos foram mantidos.");
            BoardRenderer.render(board);
        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage() + "\n");
        }
    }

    private void handleFinish() {
        GameStatus status = service.getStatus();
        if (status == GameStatus.COMPLETE_VALID) {
            System.out.println("\n🏆 Jogo encerrado com VITÓRIA! Parabéns!\n");
        } else {
            System.out.println("\n👋 Jogo encerrado. Até a próxima!\n");
        }
    }

    // ── UI helpers ────────────────────────────────────────────────────────────

    private void printWelcome() {
        System.out.println("╔══════════════════════════════╗");
        System.out.println("║      BEM-VINDO AO SUDOKU     ║");
        System.out.println("╚══════════════════════════════╝");
    }

    private void printMenu() {
        System.out.println("┌─────────────────────────────────┐");
        System.out.println("│            MENU SUDOKU          │");
        System.out.println("├─────────────────────────────────┤");
        System.out.println("│  1. Iniciar novo jogo           │");
        System.out.println("│  2. Colocar um número           │");
        System.out.println("│  3. Remover um número           │");
        System.out.println("│  4. Verificar jogo              │");
        System.out.println("│  5. Status do jogo              │");
        System.out.println("│  6. Limpar jogo                 │");
        System.out.println("│  7. Finalizar o jogo            │");
        System.out.println("└─────────────────────────────────┘");
    }

    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("❌ Valor inválido. Tente novamente: ");
            }
        }
    }
}
