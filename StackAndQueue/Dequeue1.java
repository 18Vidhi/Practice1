package StackAndQueue;
import java.util.*;
public class Dequeue1 {
    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();    //Constant time complexity and it has more power than normal stack
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println(stack.peek());
        
        System.out.println(stack.isEmpty());

    }
    


    

}
