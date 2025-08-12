package StackAndQueue;
import java.util.*;

import StackAndQueue.priorityQueue;
public class priorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> min = new PriorityQueue<>();
        min.add(30);
        min.add(10);
        min.add(60);
        min.add(20);

        while(!min.isEmpty()){
            System.out.println(min.poll());
        }

        //CustomSort
        
        //PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder);
    }
    
}
