import java.util.*;

public class CountHashMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        String str = "hello java world hello";
        String[] words = str.split(" ");
        HashMap<String, Integer> map = new HashMap<>();

        for(String word : words){
            map.put(word, map.getOrDefault(word,0) + 1);
        }

        for(Map.Entry<String, Integer> entry : map.entrySet()){
            System.out.println(entry.getKey() + "=>" + entry.getValue());


        }
    }
    
}
