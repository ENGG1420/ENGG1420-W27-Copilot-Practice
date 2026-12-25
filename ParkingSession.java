public class ParkingSession {
    private static final int MAX_MINUTES = 480;
    private int minutes;

    public ParkingSession(int minutes) {
        if (minutes < 1 || minutes > MAX_MINUTES) {
            throw new IllegalArgumentException("minutes must be 1–480");
        }
        this.minutes = minutes;
    }

    public int getMinutes() {
        return minutes;
    }

    // Deliberate defects: use the specification and tests to investigate.
    public int feeCents() {
        return (minutes / 30) * 150;
    }

    public boolean extend(int extraMinutes) {
        if (extraMinutes < 0 || minutes + extraMinutes >= MAX_MINUTES) {
            return false;
        }
        minutes += extraMinutes;
        return true;
    }
}
