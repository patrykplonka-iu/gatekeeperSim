package gatekeeperSim;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameState {
    private static final int DAYS_TO_SURVIVE = 7;

    private final Random random = new Random();

    private int day = 1;
    private int reputation = 50;
    private int money = 100;
    private int stress = 15;
    private int accepted = 0;
    private int rejected = 0;
    private int successfulInspections = 0;
    private int failedInspections = 0;

    public int getDay() {
        return day;
    }

    public int getReputation() {
        return reputation;
    }

    public int getMoney() {
        return money;
    }

    public int getStress() {
        return stress;
    }

    public int getAccepted() {
        return accepted;
    }

    public int getRejected() {
        return rejected;
    }

    public int getSuccessfulInspections() {
        return successfulInspections;
    }

    public int getFailedInspections() {
        return failedInspections;
    }

    public boolean isFinished() {
        return day > DAYS_TO_SURVIVE || reputation <= 0 || stress >= 100 || money <= 0;
    }

    public boolean won() {
        return day > DAYS_TO_SURVIVE && reputation > 0 && stress < 100 && money > 0;
    }

    public void nextDay() {
        day++;
        stress = clamp(stress + 6 + random.nextInt(5));
        money = clamp(money - 10); // codzienne koszty
    }

    public List<Visitor> generateVisitors() {
        int count = 3 + random.nextInt(3); // 3-5 osób dziennie
        List<Visitor> visitors = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            visitors.add(VisitorFactory.create(random));
        }
        return visitors;
    }

    public DecisionResult processDecision(Visitor visitor, Decision decision) {
        boolean correctDecision = (visitor.hasValidDocuments() && decision == Decision.ACCEPT)
                || (!visitor.hasValidDocuments() && decision == Decision.REJECT);

        int repDelta = 0;
        int moneyDelta = 0;
        int stressDelta = 0;

        if (decision == Decision.ACCEPT) {
            accepted++;
        } else {
            rejected++;
        }

        if (correctDecision) {
            successfulInspections++;
            repDelta += 8;
            moneyDelta += visitor.getFee();
            stressDelta -= 4;
        } else {
            failedInspections++;
            repDelta -= 12;
            moneyDelta -= 15;
            stressDelta += 9;
        }

        if (visitor.isBribeAttempt() && decision == Decision.ACCEPT) {
            moneyDelta += 25;
            repDelta -= 8;
            stressDelta += 5;
        }

        reputation = clamp(reputation + repDelta);
        money = clamp(money + moneyDelta);
        stress = clamp(stress + stressDelta);

        return new DecisionResult(correctDecision, repDelta, moneyDelta, stressDelta);
    }

    private int clamp(int value) {
        return Math.max(0, Math.min(100, value));
    }
}
