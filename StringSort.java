import java.util.*;
public class StringSort {
    public static void main(String[] args) {
        String[] fruit = {"Mango" , "Apple" , "Grapes" , "Banana" , "Litchi"};
        //Arrays.sort(fruit, (a,b) -> Integer.compare(b.length(), a.length()));

        Arrays.sort(fruit,(a,b) -> b.length() - a.length());   // Sorting by length of elements(asc)
        System.out.println("Sorted Array is: " + Arrays.toString(fruit));

        Arrays.sort(fruit,(a,b) -> a.compareTo(b));    // Sorting in alphabetical order(asc)
        System.out.println(Arrays.toString(fruit));
        
    }
    
}
