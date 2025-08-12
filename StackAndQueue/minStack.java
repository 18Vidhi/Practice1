package StackAndQueue;
import java.util.*;

class StackClass{
    Stack<Integer> Original;
    Stack<Integer> Minimum;

    public StackClass(){           //Constructor
        Original = new Stack<>();
        Minimum = new Stack<>();
    }

    public void addItem(int value){
        Original.push(value);
        if(Minimum.isEmpty() || Minimum.peek() >= value){
            Minimum.push(value);
        }

    }

    public int removeItem(){
        int removed = Original.pop();
        if(removed == Minimum.peek()){
            Minimum.pop();
        }
        return removed;

    }
    public int getMin(){
        return Minimum.peek();
    }

}
public class minStack {
    public static void main(String[] args) {
        StackClass stack = new StackClass();

        stack.addItem(5);
        stack.addItem(2);
        stack.addItem(10);
        stack.addItem(1);

        System.out.println("Current Min: " + stack.getMin()); 
        System.out.println("Removed: " + stack.removeItem()); 
        System.out.println("Current Min: " + stack.getMin()); 
        System.out.println("Removed: " + stack.removeItem()); 
        System.out.println("Current Min: " + stack.getMin()); 
 
    }
    
}

