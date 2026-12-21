package Task_2;

public class SeatQueue {
    private int size; // Size of a Queue

    private class Node {
        SeatRequest request;
        Node next;

        Node(SeatRequest request) {
            this.request = request;
            this.next = null;
        }
    }
    // Declare head (front) and tail (rear) pointer
    private Node head;
    private Node tail;

    // Declare privates as size = 0, head = tail = null
    public SeatQueue(){
        this.size = 0;
        this.head = null;
        this.tail = null;
    }
    /*
    * If there were not a counter, the method needs iteration.
    * And, The time complexity becomes O(n).
    * However, if a size counter is kept as an attribute,
    * the time complexity becomes O(1). That is the best-case,
    * which is what is wanted exactly.
    */
    public int size() {
         return size;
    }
    /*
    * The method adds a node (request) to the queue.
    * If there are not any, head and tail become the node.
    * If there are some, the node will be added at the end of the queue.
    * So, the next of tail pointer points to the node, and
    * that becomes the tail. After all, size increases one.
    */
    public void enqueue(SeatRequest request){
        if (head == null) {
            head = tail = new Node(request);
        }
        else {
            tail.next = new Node(request);
            tail = tail.next;
        }
        size++;
    }
    /*
    * The method removes a node (request) from the queue.
    * If there are not any, it returns null.
    * If there are some, it keeps the node's data (request).
    * And, head becomes its next, size decreases one.
    * So, it returns the node that is kept.
    */
    public SeatRequest dequeue(){
        if (head == null) return null;
        SeatRequest request = head.request;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return request;
    }
    /*
    * The method prints each node that represents a request.
    * The request has some information, so it actually prints them one-by-one.
    * That follows the rule FIFO. from last to first.
    */
    public void printQueue(){
        if (head == null) {
            System.out.println("Queue is empty");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.request.toString());
            current = current.next;
        }
    }
}
