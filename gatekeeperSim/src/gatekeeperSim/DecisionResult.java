package gatekeeperSim;

public record DecisionResult(boolean correctDecision, int reputationDelta, int moneyDelta, int stressDelta) {
}
