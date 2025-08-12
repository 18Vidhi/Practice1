import java.util.Arrays;
public class CustomSort {
    public static void main(String[] args) {
        Integer[] numbers = {4,2,8,6,1,9};   //Integer is a class... do not write "int", it will show error.

        // Arrays.sort(numbers,(a,b) -> Integer.compare(a,b));     // Another Sorting method

        Arrays.sort(numbers, (a,b) -> a-b);  // For Ascneding order (b-a)for descending order

        System.out.println(Arrays.toString(numbers));
    }
    
}
