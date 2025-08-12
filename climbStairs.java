import java.util.*;
public class climbStairs {

    //Space Optimization method

    public static int fibonacci(int n){
        if(n <= 1) return n;
        return fibonacci(n-1) + fibonacci(n-2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println("Number of possible combinations at " + n + " stairs are :");
        for(int i = 1; i < n; i++){
            System.out.print(fibonacci(i) + " ");
        }


        //Like fibonacci series but a little different
        // 1 1 2 5 8 13 21 34 .......climbing stairs series
        // 0 1 1 2 3 5 8 13 ........fibonacci series

        //Memoization means memorising something in memory
        //Memoization is used to remove overhead ....


    }
    
}
