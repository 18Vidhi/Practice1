import java.util.*;

public class CountSmallerRight {
    public static void main(String[] args) {
        int[] arr = {7,8,5,3,9,6};
        List<Integer> result = new ArrayList<>();
        TreeSet<Integer> set = new TreeSet<>();

        for(int i = arr.length -1; i >= 0; i--){
            set.add(arr[i]);
            result.add(0,set.headSet(arr[i]).size());
        }
        System.out.println("Elements on the right" + result);
    }
    
}
//Cipher
//Painting cost
//