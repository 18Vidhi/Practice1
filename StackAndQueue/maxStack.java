package StackAndQueue;
import java.util.*;

class StackClass {
    private Stack<Integer> original;
    private Stack<Integer> maximum;

    // Constructor
    public StackClass() {
        original = new Stack<>();
        maximum = new Stack<>();
    }


    public  void  addItem(int value) {
        original.push(value);
        if (maximum.isEmpty() || maximum.peek() <= value) {
            maximum.push(value);
        }
    }

    // Remove item from the stack
    public int removeItem() {
        if (original.isEmpty()) {
            throw new EmptyStackException();
        }

        int removed = original.pop();
        if (removed == maximum.peek()) {
            maximum.pop();
        }
        return removed;
    }

    // Get current maximum
    public int getMax() {
        if (maximum.isEmpty()) {
            throw new EmptyStackException();
        }
        return maximum.peek();
    }
}

public class maxStack {
    public static void main(String[] args) {
        StackClass stack = new StackClass();

        stack.addItem(5);
        stack.addItem(2);
        stack.addItem(10);
        stack.addItem(1);

        System.out.println("Current Max: " + stack.getMax()); 
        System.out.println("Removed: " + stack.removeItem()); 
        System.out.println("Current Max: " + stack.getMax()); 
        System.out.println("Removed: " + stack.removeItem()); 
        System.out.println("Current Max: " + stack.getMax()); 
    }
}

