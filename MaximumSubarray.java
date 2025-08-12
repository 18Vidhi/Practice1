import java.util.*;
public class MaximumSubarray {
    public static void main(String[] args) {
        int[] arr = {-2,-3,4,-1,-2,1,5,-3};
        int maxSum = Integer.MIN_VALUE;
        int newSum = 0;

        for(int i = 0; i<arr.length; i++){
            newSum = newSum + arr[i];

            if(newSum > maxSum){
                maxSum = newSum;
            }
            if(newSum < 0){
                newSum = 0;
            }
        }
        System.out.println(maxSum);
    }
    
}
