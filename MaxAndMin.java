import java.util.*;
public class MaxAndMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt(); 
        int maxNum = 0;
        int minNum = Integer.MAX_VALUE;
        while(num > 0){
            int digit = num % 10;
            if(digit > maxNum){
                maxNum = digit;
            }
            else if(digit < minNum){
                minNum = digit;
            }
            num /= 10;
        }
        System.out.println(maxNum - minNum);
        
    }
    
}
