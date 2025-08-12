package LinkedList;

//VERY IMPORTANT
class Node{
    int value;
    Node next;

    Node(int value){
        this.value = value;
        this.next = null;
    }
}
public class DetectLoop {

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

  
    public void createCycle(int indexToConnect) {
        Node tail = headNode;
        Node cycleNode = null;
        int index = 0;

        while (tail.next != null) {
            if (index == indexToConnect) {
                cycleNode = tail;
            }
            tail = tail.next;
            index++;
        }

        if (cycleNode != null) {
            tail.next = cycleNode;
            System.out.println("Cycle created at node with value: " + cycleNode.value);
        } else {
            System.out.println("Invalid index for cycle creation.");
        }
    }

    public void printList(){
        Node temp = headNode;
        while(temp != null){
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    public void getCycle(){

        if(headNode == null){
            System.out.println("Empty List");
        }
        Node slowNode = headNode;
        Node fastNode = headNode;
        while(slowNode != fastNode){
            slowNode = slowNode.next;
            fastNode = fastNode.next.next;
        }
        System.out.println("Cycle Detected");

    }


    public static void main(String[] args) {
        int[] input = {1, 7, 3, 6};
        DetectLoop list = new DetectLoop();
        list.buildList(input);

        // Optional: create a cycle (connect last node to node at index 1, i.e., value 7)
        list.createCycle(1);
        //list.printList();
        list.getCycle();
        
    }
    
}
