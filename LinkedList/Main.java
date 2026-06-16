package LinkedList;
// Node class
class Node {
    int data;
    Node next;

    // Constructor
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Main class
public class Main {

    static Node head;

    public static void main(String[] args) {

        // Initialize Linked List
        head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);

        // Display Linked List
        display();
    }

    // Method to display elements
    static void display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}
