package LinkedList;
//IMPORTANT
//6 5 3 4 7 1 2
//6 4 2 5 3 7 1
class Node{
    int value;
    Node next;

    Node(int value){
        this.value = value;
        this.next = null;
    }
}
public class EvenOdd {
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


    public static void main(String[] args) {
        
    }
    
}
