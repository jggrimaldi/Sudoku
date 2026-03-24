package sudoku.util;

import java.util.Scanner;

/**
 * Utilitário para leitura segura de entradas do terminal.
 */
public class InputReader {

    private final Scanner scanner;

    public InputReader(Scanner scanner) {
        this.scanner = scanner;
    }

    /** Lê um inteiro, repetindo até obter entrada válida. */
    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("❌ Valor inválido. Digite um número inteiro.");
            }
        }
    }

    public void close() {
        scanner.close();
    }
}
