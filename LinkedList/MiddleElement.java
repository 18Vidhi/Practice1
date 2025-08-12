package LinkedList;
//IMPORTANT QUESTION
import javax.management.RuntimeErrorException;

class Node{
    int value;
    Node next;

    Node(int value){
        this.value = value;
        this.next = null;
    }
}
public class MiddleElement {

    Node headNode;
    public void buildList(int[] input){

        if(input.length == 0){
            headNode = null;
            return;
        }
        headNode = new Node(input[0]);
        Node tailNode = headNode;

        for(int i = 1; i<input.length; i++){
            tailNode.next = new Node(input[i]);
            tailNode = tailNode.next;

        } 
    }

    public int getMiddle(){
        if(headNode == null){
            throw new RuntimeException("List is Empty");
        }
        Node slowNode = headNode;    //It jumps one at a time
        Node fastNode = headNode;    //It jumps two at a time
        while(fastNode != null && fastNode.next != null){
            slowNode = slowNode.next;
            fastNode = fastNode.next.next;
        }
        return slowNode.value;
    }

    public void printList(){
        Node temp = headNode;
        while(temp != null){
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        int[] input = {10,20,30,40,50,60};
        MiddleElement list = new MiddleElement();
        list.buildList(input);
        list.printList();
        System.out.println("Middle Element is : " + list.getMiddle());
    }

    
}
