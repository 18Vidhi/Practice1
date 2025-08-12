import java.util.*;
public class VowelSandwich {
    public static void main(String[] args) {
        String str = "aba"; // Example input
        if (isVowelSandwich(str)) {
            System.out.println("Yes, it's a vowel sandwich!");
        } else {
            System.out.println("No, it's not a vowel sandwich.");
        }
    }
    public static boolean isVowelSandwich(String str) {
        char first = str.charAt(0);
        char middle = str.charAt(1);
        char last = str.charAt(2);
        if (str.length() != 3) {
            System.out.println("Not enough length"); 
        }
        else if(first == last && !isVowel(middle) && isVowel(first)){
            return true;
        }

        //return isVowel(first) && !isVowel(middle) && isVowel(last);
    }
    public static boolean isVowel(char c) {
        c = Character.toLowerCase(c);
        return "aeiou".indexOf(c) != -1;
    }

    
}
