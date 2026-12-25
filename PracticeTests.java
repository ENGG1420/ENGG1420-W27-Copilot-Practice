public class PracticeTests {
    private static int passed;
    private static int failed;
    private static void check(boolean condition) {
        if (!condition) throw new AssertionError("condition failed");
    }
    private static void test(String name, Runnable action) {
        try {
            action.run();
            passed++;
            System.out.println("PASS " + name);
        } catch (AssertionError | RuntimeException e) {
            failed++;
            System.out.println("FAIL " + name + ": " + e.getMessage());
        }
    }
    private static void expectInvalid(int duration) {
        try {
            new ParkingSession(duration);
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Invalid duration accepted");
    }
    public static void main(String[] args) {
        test("constructor boundaries", () -> {
            check(new ParkingSession(1).getMinutes() == 1);
            check(new ParkingSession(480).getMinutes() == 480);
            expectInvalid(0);
            expectInvalid(481);
        });
        test("started billing blocks", () -> {
            check(new ParkingSession(1).feeCents() == 150);
            check(new ParkingSession(30).feeCents() == 150);
            check(new ParkingSession(31).feeCents() == 300);
        });
        test("ordinary extension", () -> {
            ParkingSession s = new ParkingSession(30);
            check(s.extend(15));
            check(s.getMinutes() == 45);
        });
        test("exact maximum", () -> {
            ParkingSession s = new ParkingSession(470);
            check(s.extend(10));
            check(s.getMinutes() == 480);
        });
        test("invalid extensions preserve state", () -> {
            ParkingSession s = new ParkingSession(470);
            check(!s.extend(0));
            check(!s.extend(-1));
            check(!s.extend(11));
            check(!s.extend(Integer.MAX_VALUE));
            check(s.getMinutes() == 470);
        });
        System.out.printf("%d passed, %d failed%n", passed, failed);
        if (failed != 0) System.exit(1);
    }
}
