package LinkedList;
class Node{
    int data;
    Node next;
}

class LinkedList{
    Node head;
    public void addFirst(int val){
        Node newNode = new Node();
        newNode.data = val;
        newNode.next = head;
        head = newNode;
    }
    public void addLast(int val) {
        Node newNode = new Node();
        newNode.data = val;
        newNode.next = null;

        // If list is empty, new node becomes the head
        if (head == null) {
            head = newNode;
            return;
        }

        // Traverse to the last node
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        // Append new node
        temp.next = newNode;
    }
    public void printList(){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    public int search(int key){
        Node temp = head;
        int pos = 1;
        while(temp != null){
            if(temp.data == key){
                return pos;
            }
            temp = temp.next;
            pos++;
        }
        return -1;  //if element is not found
    }


}

public class List1 {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.addFirst(10);
        list.addFirst(5);
        list.addFirst(0);

        list.addLast(20);
        list.printList();
        list.search(5);

        
    }
    
}
