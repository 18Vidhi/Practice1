import java.util.*;
public class MaxArea {
    public static void main(String[] args) {
        int[] arr = {1,8,6,2,5,4,8,3,7};
        int left = 0;
        int right = arr.length - 1;
        int maxArea = 0;
        while(left < right){
            int area = Math.min(arr[left] , arr[right]) * (right - left);
            maxArea = Math.max(maxArea, area);
            if(arr[left] < arr[right]){
                left++;
            }
            else{
                right --;
            }

        }
        System.out.println(maxArea);
    }
    
}
