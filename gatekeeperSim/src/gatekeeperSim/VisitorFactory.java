package gatekeeperSim;

import java.util.Random;

public final class VisitorFactory {
    private static final String[] NAMES = {
            "Lena S.", "Marek K.", "Daria P.", "Igor V.", "Amira N.", "Tomas R.", "Sara D."
    };
    private static final String[] REASONS = {
            "handel", "odwiedziny rodziny", "tranzyt", "praca sezonowa", "dostawa medyczna"
    };

    private VisitorFactory() {
    }

    public static Visitor create(Random random) {
        String name = NAMES[random.nextInt(NAMES.length)];
        String reason = REASONS[random.nextInt(REASONS.length)];
        boolean validDocuments = random.nextDouble() < 0.68;
        boolean bribeAttempt = random.nextDouble() < 0.18;
        int fee = 10 + random.nextInt(21); // 10-30

        return new Visitor(name, reason, validDocuments, bribeAttempt, fee);
    }
}
