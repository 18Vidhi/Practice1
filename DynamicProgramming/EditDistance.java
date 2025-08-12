package DynamicProgramming;
import java.util.Scanner;
public class EditDistance {

    public static int EditDistance(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        int[][] dp = new int[m + 1][n + 1];

        // Initialize base cases
        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;

        // Fill the DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1];
                else
                    dp[i][j] = 1 + Math.min(
                        dp[i - 1][j - 1], // Substitution
                        Math.min(dp[i - 1][j], // Deletion
                                 dp[i][j - 1]) // Insertion
                    );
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

        int distance = EditDistance(s1, s2);
        System.out.println("Edit distance between \"" + s1 + "\" and \"" + s2 + "\": " + distance);

        scanner.close();
    }
}
