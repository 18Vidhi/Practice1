import java.util.*;
public class PalindromeASCII {
    public static void main(String[] args) {
        //Count the sum of ASCII value if string is Palindrome
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int left = 0;
        int right = s.length() - 1;
        boolean isPalindrome = true;
        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                isPalindrome = false;
            }
            left ++;
            right --;
        }
        if(isPalindrome){
            System.out.println("String is Palindrome");
            int sum = 0;
            for(int i = 0; i< s.length() ;i++){
                sum = s.charAt(i) + sum;
            }
            System.out.println(sum);
        }
        else{
            System.out.println(-1);
        }
        

    }
    
}
