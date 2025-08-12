import java.util.*;
public class BuyAndSell{
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int[] arr = {7,1,5,3,6,4};
        int maxProfit = 0;
        int minProfit = Integer.MAX_VALUE;
        for(int price : arr){
            if(price < minProfit){
                minProfit = price;
            }
            else{
                int profit = price - minProfit;
                maxProfit = Math.max(maxProfit, profit);
            }
        }
        System.out.println(maxProfit);

    }
    
}
