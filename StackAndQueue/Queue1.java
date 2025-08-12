package StackAndQueue;
import java.util.*;

//Queue is a Interface
//Queue is used with LinkedList, PriorityQueue, ArrayDeque

//PollFirst to remove item from Queue
//AddLast to add item in Queue
//PeekFirst to check the first element

class MakeQueue{
    Stack<Integer> inputStack;
    Stack<Integer> outputStack;

    public void StackClass(){           
        inputStack = new Stack<>();
        outputStack = new Stack<>();

    }
    public void addValue(int value){
       inputStack.push(value);
    }
    public void remove_item(){
        if(outputStack.isEmpty()){
            while(inputStack.isEmpty() == false){
                int num = inputStack.pop();
                outputStack.push(num);
            }
            outputStack.pop();
        }
    }
    public void printQueue(){
        while(outputStack.isEmpty()){
            outputStack.peek();
        }

    }
}
public class Queue1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MakeQueue stack1 = new MakeQueue();
        stack1.addValue(10);
        stack1.addValue(20);
        stack1.addValue(30);
        stack1.addValue(40);

        

    }
    
}
