import java.util.*;
public class FoldedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i< arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int left = 0;
        int right = arr.length - 1;
        ArrayList<Integer> newArray = new ArrayList<>();
        while(left < right){
            newArray.add(arr[left] + arr[right]);
            left ++;
            right --;

        }
        if(arr.length % 2 != 0){
            newArray.add(arr[left]);
        }
        System.out.println(newArray);


    }
    
}
