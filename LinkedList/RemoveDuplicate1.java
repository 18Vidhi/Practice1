package LinkedList;
//Remove duplicate from sorted LinkedList
class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class RemoveDuplicate1{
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

    public void remove(int[] input){
        Node temp = headNode;
        if(temp == null){
            System.out.println("List in Empty");
        }
        while(temp.next != null){
            if(temp.data == temp.next.data){
                temp.next = temp.next.next;
            }
            else{
                temp = temp.next;
            }
        }
        System.out.println("No duplicate value");
    }

    public void printList(){
        Node temp = headNode;
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        int[] input = {10,20,30,30,40,50};
        BuildLinkedList list = new BuildLinkedList();
        list.buildList(input);
        list.printList();


    }

    
}
