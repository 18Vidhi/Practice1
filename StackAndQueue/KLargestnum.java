package StackAndQueue;
import java.util.*;
public class KLargestnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5,20,3,100,11,70};
        int k = 3;

        PriorityQueue<Integer> nums = new PriorityQueue<>((a,b) -> b-a);    
        for(int i = 0; i < arr.length; i++){
            nums.add(arr[i]);
        }
        for(int i = 0; i < k; i++){
            System.out.println(nums.poll());
        }



    }
    
}
