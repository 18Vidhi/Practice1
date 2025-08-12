package DynamicProgramming;
import java.util.*;
public class SpellChecker {

    public static int EditDistance(String s1, String s2, int Ci, int Cd, int Cs) {
        int m = s1.length();
        int n = s2.length();

        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) dp[i][0] = i * Cd;
        for (int j = 0; j <= n; j++) dp[0][j] = j * Ci;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1]; // No operation
                else
                    dp[i][j] = Math.min(dp[i - 1][j] + Cd,              // Deletion
                                 Math.min(dp[i][j - 1] + Ci,            // Insertion
                                          dp[i - 1][j - 1] + Cs));      // Substitution
            }
        }
        return dp[m][n];
    }

    // Suggest closest words based on minimum edit distance
    public static List<String> getSuggestions(String input, List<String> dictionary, int Ci, int Cd, int Cs) {
        int minDistance = Integer.MAX_VALUE;
        List<String> suggestions = new ArrayList<>();

        for (String word : dictionary) {
            int dist = EditDistance(input, word, Ci, Cd, Cs);
            if (dist < minDistance) {
                minDistance = dist;
                suggestions.clear();
                suggestions.add(word);
            } else if (dist == minDistance) {
                suggestions.add(word);
            }
        }
        return suggestions;
    }
    public static void main(String[] args) {
        // Dictionary of words
        List<String> dictionary = Arrays.asList("cred", "bet", "shat", "that", "brad", "cart", "brat", "card");

        // Operation costs
        int Ci = 1, Cd = 1, Cs = 1;

        // Input word
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word to check spelling: ");
        String input = scanner.nextLine();
        
        // Get suggestions
        List<String> suggestions = getSuggestions(input, dictionary, Ci, Cd, Cs);

        // Output
        System.out.println("Suggestions: " + suggestions);

        scanner.close();
    }
}
