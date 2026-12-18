/** Small helper for the tests: counts passed and failed checks. */
public class Check {

    static int passed = 0;
    static int failed = 0;

    static void isTrue(boolean condition, String message) {
        if (condition) {
            passed++;
        } else {
            failed++;
            System.out.println("  FAILED: " + message);
        }
    }

    static void equal(int expected, int actual, String message) {
        isTrue(expected == actual, message + " (expected " + expected + ", got " + actual + ")");
    }

    static void equal(String expected, String actual, String message) {
        isTrue(expected.equals(actual), message + " (expected " + expected + ", got " + actual + ")");
    }
}
