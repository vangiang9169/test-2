import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        // Chỉ cần thử các ước lẻ đến căn bậc hai của n.
        // Dùng phép chia để tránh tràn số khi tính d * d.
        for (int d = 3; d <= n / d; d += 2) {
            if (n % d == 0) return false;
        }
        return true;
    }

    static String solve(String line) {
        if (line == null) return "INVALID INPUT";
        try {
            int n = Integer.parseInt(line.trim());
            return isPrime(n) ? "PRIME" : "NOT PRIME";
        } catch (NumberFormatException ex) {
            return "INVALID INPUT";
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println(solve(reader.readLine()));
    }
}
