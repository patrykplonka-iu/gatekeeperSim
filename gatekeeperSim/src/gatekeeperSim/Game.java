package gatekeeperSim;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Game {

    public void run() {
        Locale.setDefault(Locale.forLanguageTag("pl-PL"));
        try (Scanner scanner = new Scanner(System.in)) {
            GameState gameState = new GameState();

            printWelcome();

            while (!gameState.isFinished()) {
                printDayHeader(gameState);
                List<Visitor> visitors = gameState.generateVisitors();

                for (int i = 0; i < visitors.size(); i++) {
                    Visitor visitor = visitors.get(i);
                    inspectVisitor(scanner, gameState, visitor, i + 1, visitors.size());
                    if (gameState.isFinished()) {
                        break;
                    }
                }

                if (!gameState.isFinished()) {
                    gameState.nextDay();
                }
            }

            printSummary(gameState);
        }
    }

    private void printWelcome() {
        System.out.println("=== Gatekeeper Sim ===");
        System.out.println("Jesteś strażnikiem granicznym małego miasta.");
        System.out.println("Przetrwaj 7 dni utrzymując reputację, budżet i stres pod kontrolą.");
        System.out.println("Wybieraj: [A]kceptuj albo [O]drzuć odwiedzającego.\n");
    }

    private void printDayHeader(GameState gameState) {
        System.out.printf("%n--- Dzień %d ---%n", gameState.getDay());
        System.out.printf("Reputacja: %d | Budżet: %d | Stres: %d%n",
                gameState.getReputation(), gameState.getMoney(), gameState.getStress());
    }

    private void inspectVisitor(Scanner scanner, GameState gameState, Visitor visitor, int index, int total) {
        System.out.printf("%n[%d/%d] %s%n", index, total, visitor.getName());
        System.out.println("Cel wizyty: " + visitor.getReason());
        System.out.println("Dokumenty: " + visitor.getDocumentsDescription());
        if (visitor.isBribeAttempt()) {
            System.out.println("⚠ Podejrzane zachowanie: delikatna sugestia łapówki.");
        }

        Decision decision = askDecision(scanner);
        DecisionResult result = gameState.processDecision(visitor, decision);

        if (result.correctDecision()) {
            System.out.println("Dobra decyzja.");
        } else {
            System.out.println("Zła decyzja! Miasto odczuwa konsekwencje.");
        }

        System.out.printf("Zmiany -> Reputacja: %+d | Budżet: %+d | Stres: %+d%n",
                result.reputationDelta(), result.moneyDelta(), result.stressDelta());
        System.out.printf("Aktualnie -> Reputacja: %d | Budżet: %d | Stres: %d%n",
                gameState.getReputation(), gameState.getMoney(), gameState.getStress());
    }

    private Decision askDecision(Scanner scanner) {
        while (true) {
            System.out.print("Decyzja [A/O]: ");
            String raw = scanner.nextLine().trim().toUpperCase(Locale.ROOT);
            if ("A".equals(raw)) {
                return Decision.ACCEPT;
            }
            if ("O".equals(raw)) {
                return Decision.REJECT;
            }
            System.out.println("Niepoprawny wybór. Użyj A (akceptuj) lub O (odrzuć).");
        }
    }

    private void printSummary(GameState gameState) {
        System.out.println("\n=== Podsumowanie symulacji ===");
        System.out.println(gameState.won()
                ? "✅ Udało Ci się utrzymać porządek przez cały tydzień!"
                : "❌ Nie udało się utrzymać równowagi miasta.");
        System.out.printf("Dni ukończone: %d%n", Math.min(gameState.getDay() - 1, 7));
        System.out.printf("Poprawne kontrole: %d | Błędne kontrole: %d%n",
                gameState.getSuccessfulInspections(), gameState.getFailedInspections());
        System.out.printf("Zaakceptowani: %d | Odrzuceni: %d%n",
                gameState.getAccepted(), gameState.getRejected());
        System.out.printf("Końcowe statystyki -> Reputacja: %d | Budżet: %d | Stres: %d%n",
                gameState.getReputation(), gameState.getMoney(), gameState.getStress());
    }
}
