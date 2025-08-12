package StackAndQueue;
import java.util.*;
class StackClass{
    Stack<Integer> Time;
    int[] position = {2,4,6};
    int[] Speed = {3,1,2};
    int target = 20;

    public StackClass(){
        Time = new Stack<>();
        
    }

    public void timeCalculate(){

        for(int i = 2; i >= 0; i--){
            int t = (target - position[i]) / Speed[i];
            if(Time.isEmpty() ||Time.peek() < t){
                Time.add(t);
            }
        } 
        
    }
    public void printStack(){
        int count = 0;
        for(int val : Time){
            count++;
        }
        System.out.println("Number of Cars: "+count);
    }
}
public class CarFleet {
    public static void main(String[] args) {
        StackClass stack = new StackClass();
        stack.timeCalculate();
        stack.printStack();
        
        
    }
    
}
