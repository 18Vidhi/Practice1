import java.util.HashSet;
import java.util.Set;

public class LongestSubstring {
    public static int Longest(String str){
        //abc
        int n = str.length() - 1;
        int count = 0;
        int maxLength = 0;
        Set<Character> str1 = new HashSet<>();
        for(int i = 0 ; i < n ; i++){
            while(str1.contains(str.charAt(i))){
                str1.remove(str.charAt(count));
                count++;
            }
            str1.add(str.charAt(i));
            maxLength = Math.max(maxLength, i - count + 1);
        }
        return maxLength;
    }
    public static void main(String[] args) {
        //Scanner scn = new Scanner(System.in);
        String str = "abcabcbb";
        int result =  Longest(str);
        System.out.println(result);
    }
    
}
