package LinkedList;
import java.util.*;
class Node{
    int value;
    Node next;

    Node(int value){
        this.value = value;
        this.next = null;
    }
}

public class BuildLinkedList{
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

    public void printList(){
        Node temp = headNode;
        while(temp != null){
            System.out.println(temp.value);
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        int[] input = {10,20,30,40,50};
        BuildLinkedList list = new BuildLinkedList();
        list.buildList(input);
        list.printList();

    }

    public void remove(int[] input) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'remove'");
    }
    
}
