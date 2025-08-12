package DynamicProgramming;
import java.util.Scanner;
public class WeightedEditDistance {
    public static int EditDistance(String s1, String s2, int Ci, int Cd, int Cs) {
        int m = s1.length();
        int n = s2.length();

        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i * Cd;  // All deletions
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j * Ci;  // All insertions
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1]; // No cost if characters match
                } else {
                    int insertCost = dp[i][j - 1] + Ci;
                    int deleteCost = dp[i - 1][j] + Cd;
                    int substituteCost = dp[i - 1][j - 1] + Cs;
                    dp[i][j] = Math.min(insertCost, Math.min(deleteCost, substituteCost));
                }
            }
        }
        return dp[m][n];
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = scanner.nextLine();

        System.out.print("Enter second string: ");
        String s2 = scanner.nextLine();

        System.out.print("Enter insertion cost (Ci): ");
        int Ci = scanner.nextInt();

        System.out.print("Enter deletion cost (Cd): ");
        int Cd = scanner.nextInt();

        System.out.print("Enter substitution cost (Cs): ");
        int Cs = scanner.nextInt();

        int distance = EditDistance(s1, s2, Ci, Cd, Cs);
        System.out.println("Minimum weighted edit distance: " + distance);
        scanner.close();
    }
}
