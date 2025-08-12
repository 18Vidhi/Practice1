import java.util.*;
public class GreedyAlgo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cash = sc.nextInt();
        int[] money = {1,2,5,10,20,50,100,200,500,2000};

        // can use custom sort to sort the array if not already sorted
        
        ArrayList<Integer> arr1 = new ArrayList<>();
        
        for(int i = money.length - 1; i >= 0 ; i--){
            while(cash >= money[i]){
                arr1.add(money[i]);
                cash = cash - money[i];
                    
            }
        }
        System.out.println(arr1);
    }    
}
