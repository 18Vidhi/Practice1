import java.util.*;
public class CandyDistribution {
    public static void main(String[] args) {
        int[] ratings = {1, 3, 2, 1};
        int[] candies = {1,1,1,1};
        
        for(int i = 0 ; i< ratings.length - 1; i++){
            if(ratings[i] < ratings[i+1]){
                candies[i+1] = candies[i+1] + 1;
            }else if(ratings[i] > ratings[i+1]){
                candies[i] = candies[i] + 1;
            }

        }
        System.out.println(Arrays.toString(candies));
    }
    
}
