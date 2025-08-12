import java.util.*;
public class nonRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();

        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : str.toCharArray()){
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        for(char ch : str.toCharArray()){
            if(map.get(ch) == 1){
                System.out.println("firts non repeating value is : "+ ch);
                return;
            }
        }
        System.out.println("No non-repeating Character");

    }
    
}
