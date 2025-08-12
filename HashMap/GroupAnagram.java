package HashMap;
import java.util.*;
public class GroupAnagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] words = new String[n];

        for(int i = 0; i<n; i++){
            words[i] = sc.next();
        }
        System.out.println(groupanagram(words));

    }

    public static List<List<String>> groupanagram(String[] words){
        Map<String, List<String>> map = new HashMap<>();
        for(String word : words){
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            if(!map.containsKey(key)){
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(word);
        }
        return new ArrayList<>(map.values());

    }
    
}
