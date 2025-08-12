import java.util.*;
public class CharacterSort {
    public static void main(String[] args) {
        Character[] ch = {'a','c','z','d','r'};
        
        Arrays.sort(ch,(a,b) -> a-b);    //to sort Character Array
        System.out.println(Arrays.toString(ch));
    }
    
}
