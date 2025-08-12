package StackAndQueue;
import java.util.*;
import java.util.PriorityQueue;
import java.util.Scanner;

public class KSmallestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {7,10,4,3,20,15};
        int k = 3;

        PriorityQueue<Integer> nums = new PriorityQueue<>((a,b) -> a-b);
        for(int i = 0; i < arr.length; i++){
            nums.add(arr[i]);
        }    

        for(int i = 0; i < k-1; i++){
            nums.poll();
        }
        System.out.println(nums.peek());
        

    }
    
}
