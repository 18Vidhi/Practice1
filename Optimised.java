public class Optimised {
    public static int optimizedEditDistance(String s1, String s2, int Ci, int Cd, int Cs) {
    int m = s1.length();
    int n = s2.length();

    // Ensure s2 is the shorter string to reduce memory
    if (n > m) {
        // Swap to ensure the smaller string defines array size
        return optimizedEditDistance(s2, s1, Ci, Cd, Cs);
    }

    int[] prev = new int[n + 1];
    int[] curr = new int[n + 1];

    for (int j = 0; j <= n; j++) {
        prev[j] = j * Ci;  // Cost of inserting all characters of s2
    }

    for (int i = 1; i <= m; i++) {
        curr[0] = i * Cd;  // Cost of deleting all characters up to i in s1
        for (int j = 1; j <= n; j++) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                curr[j] = prev[j - 1];
            } else {
                curr[j] = Math.min(
                    prev[j - 1] + Cs,            // substitution
                    Math.min(
                        prev[j] + Cd,           // deletion
                        curr[j - 1] + Ci        // insertion
                    )
                );
            }
        }

        // Swap rows for next iteration
        int[] temp = prev;
        prev = curr;
        curr = temp;
    }

    return prev[n]; // Final answer is in prev[n] after swap
}

    
}
