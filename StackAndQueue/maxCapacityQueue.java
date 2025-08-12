package StackAndQueue;
import java.util.*;
class SimpleQueue{
    Deque<Integer> mainQueue;
    int maxCapacity;

    public SimpleQueue(int capacity){
        mainQueue = new ArrayDeque<>();
        maxCapacity = capacity;
    }

    public void addItem(int value){
        if(mainQueue.size() < maxCapacity){
            mainQueue.addLast(value);
        }else{
            System.out.println("Queue is full");
        }
    }

    public int removeItem(){
        return mainQueue.pollFirst();
    }
    public void 

}
public class maxCapacityQueue {
    
}
