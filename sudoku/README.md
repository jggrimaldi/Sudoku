# 🎮 Sudoku em Java

Projeto de Sudoku em terminal seguindo boas práticas de organização com pacotes Java.

## 📁 Estrutura de Pastas

```
sudoku/
└── src/
    └── sudoku/
        ├── Main.java               ← Ponto de entrada
        ├── model/
        │   ├── Board.java          ← Representa o tabuleiro (estado do jogo)
        │   └── GameStatus.java     ← Enum de estados: NOT_STARTED, INCOMPLETE, etc.
        ├── service/
        │   └── GameService.java    ← Toda a lógica de negócio do jogo
        ├── ui/
        │   ├── Menu.java           ← Menu interativo e leitura de inputs
        │   └── BoardRenderer.java  ← Responsável apenas por renderizar o tabuleiro
        └── util/
            ├── Validator.java      ← Validações: índices, números, regras do Sudoku
            └── PuzzleProvider.java ← Fornece o puzzle inicial
```

## ▶️ Como Compilar e Executar

```bash
# Entrar na pasta src
cd sudoku/src

# Compilar todos os arquivos
javac sudoku/model/*.java sudoku/util/*.java sudoku/service/*.java sudoku/ui/*.java sudoku/Main.java

# Executar
java sudoku.Main
```

## 🕹️ Funcionalidades do Menu

| Opção | Descrição |
|-------|-----------|
| 1 | Iniciar novo jogo |
| 2 | Colocar um número (num, coluna, linha) |
| 3 | Remover um número (coluna, linha) |
| 4 | Verificar situação atual do jogo |
| 5 | Ver status (não iniciado / incompleto / completo) |
| 6 | Limpar números inseridos pelo jogador |
| 7 | Finalizar o jogo |

## 🏗️ Princípios Aplicados

- **Separação de responsabilidades** — cada classe tem uma única função
- **Pacotes por camada** — `model`, `service`, `ui`, `util`
- **Encapsulamento** — `Board` expõe apenas métodos necessários
- **Exceções semânticas** — `IllegalArgumentException` para inputs, `IllegalStateException` para regras de negócio
