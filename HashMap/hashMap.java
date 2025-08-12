package HashMap;
import java.util.*;

public class hashMap {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Apple",3);
        map.put("banana" , 5);
        map.put("Apple", 7);     //value of apple is updated

        //
        for(Map.Entry<String, Integer> entry : map.entrySet()){
            System.out.println(entry.getKey() + "=>" + entry.getValue());

        }

        for(String key : map.keySet()){
            System.out.println(key + "=>" + map.get(key));
        }
        
        //map.put(num, map.getOrDefault(num, 0) + 1);      //if num is not there it return 0.Used to count frequencies

        //Map<String, Integer> map = new HashMap<>();
    }
    
}

//ArrayList<> is a class and List<> is a Interface
//We can create hashmap with "Map" only, no need to write HashMap
//put(key, value) - used to add value in HashMap
//get(key) - return value of key , (null if not present)
//containsKey(key) - to check if it contains particular key (true or false)
//containsValue(value)- to check if it contains particular value (true or false)
//remove(key) - to remove a key
//isEmpty()- check if map is empty
//keySet()
//values()-
//valueSet()
