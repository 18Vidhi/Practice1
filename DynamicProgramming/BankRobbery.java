package DynamicProgramming;
import java.util.*;

//You can not loot from adjacent banks
//Last and first banks are not connected 

//Use BigInteger for large fibonacci number/value 
//Replace int with BigInteger
import java.math.BigInteger;

//This is Space Optimization method
public class BankRobbery {

    public static int maximizeLoot(int[] bankLineup){
    int n = bankLineup.length;
    if(n == 0){
        return 0;
    }
    if(n == 1){
        return bankLineup[0];
    }
    int[] dp = new int[n];
    dp[0] = bankLineup[0];
    dp[1] = Math.max(bankLineup[0] , bankLineup[1]);

    for(int i = 2; i < n; i++){
        dp[i] = Math.max(bankLineup[i] + dp[i-2] , dp[i - 1]);
    }
    return dp[n-1];

}

    public static void main(String[] args) {
        //Space Optimization is one method of DP
        //Dynamic Programming Array method is another method(dp array)

        int[] bankLineup = {2,7,9,3,1};

        int maxLoot = maximizeLoot(bankLineup);

        System.out.println("Maximum Haul is $" + maxLoot);


    }
    
}
