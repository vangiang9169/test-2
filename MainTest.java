public class MainTest {
    private static int passed = 0;

    private static void check(String input, String expected) {
        String actual = Main.solve(input);
        if (!expected.equals(actual)) {
            throw new AssertionError("Input " + input + " -> " + actual + ", expected " + expected);
        }
        passed++;
    }

    public static void main(String[] args) {
        check("-2147483648", "NOT PRIME");
        check("-7", "NOT PRIME");
        check("0", "NOT PRIME");
        check("1", "NOT PRIME");
        check("2", "PRIME");
        check("3", "PRIME");
        check("4", "NOT PRIME");
        check(" 17 ", "PRIME");
        check("49", "NOT PRIME");
        check("97", "PRIME");
        check("221", "NOT PRIME");
        check("2147483647", "PRIME");
        check("2147483648", "INVALID INPUT");
        check("3.5", "INVALID INPUT");
        check("2 3", "INVALID INPUT");
        check("abc", "INVALID INPUT");
        check("", "INVALID INPUT");
        check(null, "INVALID INPUT");
        System.out.println("Passed " + passed + " tests.");
    }
}
