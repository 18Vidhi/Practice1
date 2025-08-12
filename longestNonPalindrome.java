import java.util.*;
public class longestNonPalindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Find the longest non palindromic substring of a given word

        String S = "malayalam";
        int left = 0;
        int right = S.length() - 1;
        boolean isPalindrome = true; 

        while(left < right){
            if(S.charAt(left) != S.charAt(right)){
                left++;
                right--;
                isPalindrome = false;
            }
            
        }
        if(isPalindrome){
            int n = 1;
            String result = S.substring(n,S.length());
            System.out.println(result);

        }
        input.close();

    

    }
    
}
