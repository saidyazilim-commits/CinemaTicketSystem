package Task_3;

public class CancellationStack {
    private int size; // The size of the stack

    // Node class encapsulates the "next" and an object from "CancellationRecord".
    private class Node {
        Node next;
        CancellationRecord cancellationRecord;
        Node(CancellationRecord cancellationRecord) {
            this.cancellationRecord = cancellationRecord;
            this.next = null;
        }
    }

    // a "head" pointer that points to the top element of the stack
    private Node head;

    // A constructor to construct an object from this class
    public CancellationStack() {
        head = null;
        size = 0;
    }

    // Push method that pushes new nodes made of the cancellationRecord object into the stack
    // and increases its size by 1.
    public void push(CancellationRecord cancellationRecord) {
        Node newNode = new Node(cancellationRecord);
        newNode.next = head;
        head = newNode;
        size++;
    }

    /*
    * A pop method that removes a node from the stack and returns the popped record.
    * Then, decreases its size by 1.
    */
    public CancellationRecord pop() {
        // Check for the head pointer if null or not
        if (head == null) {
            return null;
        }
        CancellationRecord record = head.cancellationRecord;
        head = head.next;
        size--;
        return record;
    }

    /*
    * a peek method returns a cancellationRecord without removing it
    */
    public CancellationRecord peek() {
        if (head == null) {
            return null;
        }
        CancellationRecord record = head.cancellationRecord;
        return record;
    }

    /*
    * A printStack method prints each cancellationRecord starting from the latest added node.
    */
    public void printStack() {
        if (head == null) {
            System.out.println("Stack is empty!");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.cancellationRecord + " ");
            current = current.next;
        }
    }
}
