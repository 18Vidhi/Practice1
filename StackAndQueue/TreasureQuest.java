package StackAndQueue;
import java.util.*;

class StackClass{
    Stack<String> bag;

    public StackClass(){           //Constructor
        bag = new Stack<>();
    }

    public void addItem(String item){
        int limit = 3;
        if(bag.size() >= limit){
            System.out.println("Stack overflow");
        }
        bag.push(item);
    }
    public void remove(){
        bag.pop();
    }

}
public class TreasureQuest {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StackClass stack = new StackClass();
        int count = 5;
        for(int i = 0; i<count; i++){
            String item = sc.next();
            stack.addItem(item);
        }
        System.out.println(stack);
           
        
    }
}
