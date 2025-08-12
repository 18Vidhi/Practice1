package LinkedList;
class Node{
    int data;
    Node next;
}
class LinkedList{
    Node head;
    int size;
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
    public int Intersection(LinkedList list1, LinkedList list2){
        int len1 = list1.size;
        int len2 = list2.size;
        Node head1 = list1.head;
        Node head2 = list2.head;
        if(len1 > len2){
            int diffSize = len1 - len2;
            while(diffSize != 0){
                head1 = head1.next;
            }
        }



    }

}
public class Intersection {
    public static void main(String[] args) {
        LinkedList list1 = new LinkedList();
        list1.addFirst(99);
        list1.addFirst(42);
        list1.addFirst(15);
        list1.addFirst(8);
        list1.addFirst(4);
        list1.printList();

        LinkedList list2 = new LinkedList();
        list2.addFirst(99);
        list2.addFirst(42);
        list2.addFirst(23);
        list2.addFirst(16);
        list2.printList();
    }
    
}
