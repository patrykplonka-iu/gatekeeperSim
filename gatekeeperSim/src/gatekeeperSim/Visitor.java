package gatekeeperSim;

public class Visitor {
    private final String name;
    private final String reason;
    private final boolean validDocuments;
    private final boolean bribeAttempt;
    private final int fee;

    public Visitor(String name, String reason, boolean validDocuments, boolean bribeAttempt, int fee) {
        this.name = name;
        this.reason = reason;
        this.validDocuments = validDocuments;
        this.bribeAttempt = bribeAttempt;
        this.fee = fee;
    }

    public String getName() {
        return name;
    }

    public String getReason() {
        return reason;
    }

    public boolean hasValidDocuments() {
        return validDocuments;
    }

    public boolean isBribeAttempt() {
        return bribeAttempt;
    }

    public int getFee() {
        return fee;
    }

    public String getDocumentsDescription() {
        return validDocuments ? "Kompletne i poprawne" : "Braki / niezgodności";
    }
}
