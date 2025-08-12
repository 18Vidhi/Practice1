package StackAndQueue;
import java.util.*;
class mainStack{
    Queue<Integer> inputQueue;
    Queue<Integer> outputQueue;

    public mainStack(){
        inputQueue = new ArrayDeque<>();
        outputQueue = new ArrayDeque<>();     
    }

    public void addItem(int x){
        inputQueue.add(x);
        while(!outputQueue.isEmpty()){
            inputQueue.add(outputQueue.poll());
        }
        outputQueue = inputQueue;
        inputQueue = new ArrayDeque<>();

    }
    
    public int removeItem(){
       return outputQueue.poll();
    }

    public void printStack(){
        for(int val : outputQueue){
            System.out.print(val + " ");
        }
        System.out.println();

    }

}
public class StackUsingQueue {
    public static void main(String[] args) {
        mainStack Stack1 = new mainStack();
        Stack1.addItem(10);
        Stack1.addItem(20);
        Stack1.addItem(30);
        Stack1.printStack();


    }
    
}
