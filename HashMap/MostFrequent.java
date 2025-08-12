package HashMap;
import java.util.*;
public class MostFrequent {
    public static void main(String[] args) {
        //Print k elements which are most frequent
        //Ex - 1112233 , k = 2
        //Output - 1 2 
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];    

        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();  //no. of output you need

        PriorityQueue<Map.Entry<Integer, Integer>> heap = new PriorityQueue<>((a,b) -> a.getValue() - b.getValue());
        for(Map.Entry<Integer,Integer> entry : FreqMap.entrySet){
            heap.add(entry);
            if(heap.size() > k){
                heap.poll();
            }

        }
        List<Integer> result = new ArrayList<>();
        
        

    }

    public static int maxFrequency(int[] arr){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num : arr){
            map.put(num,map.getOrDefault(num,0) + 1);
        }

    }
    
}
