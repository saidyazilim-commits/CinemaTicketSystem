package Task_1;

public class TicketList {
    private class Node {
        Node next;
        Ticket ticket;
        Node(Ticket t) {
            ticket = t;
            this.next = null;
        }
    }

    private Node head;

    /* Big-O complexity of the method is:
    *  Best Case: O(1).
    *  Worst Case: O(n).
    *  Because Empty list inserts at head immediately.
    *  Otherwise, it traverses to the last node before appending. */
    public void addTicket(Ticket t) {
        if (head == null) {
            head = new Node(t);
        }
        else {
            Node current = head;

            while (current.next != null) {
                current = current.next;
            }
            current.next = new Node(t);
        }
    }

    /* Big-O Complexity of the method is:
    *  Best Case: O(1).
    *  Worst Case: O(n).
    *  Because If the match is at the first checked node, it stops early.
    *  Otherwise, it scans up to the end of the list. */
    public void removeTicket(int id) {
        if (head == null) {
            return;
        } else if (head.ticket.getTicketId() == id) {
            head = head.next;
            return;
        } else {
            Node current = head;
            while (current.next != null) {
                if (current.next.ticket.getTicketId() == id) {
                    current.next = current.next.next;
                    break;
                }
                current = current.next;
            }
        }
    }

    /* Big-O Complexity of the method is:
    *  Best Case: O(1).
    *  Worst Case: O(n).
    *  Because it returns immediately if it found at the start.
    *  Otherwise, it traverses through the list. */
    public Ticket findTicket(int id) {
        if (head == null) {
            return null;
        }
        else {
            Node current = head;
            while (current != null) {
                if (current.ticket.getTicketId() == id) {
                    return current.ticket;
                }
                current = current.next;
            }
            return null;
        }
    }

    /* Big-O Complexity of the method is:
    *  Best Case: O(n).
    *  Worst Case: O(n).
    *  Because it always visits every node from head to null. */
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.println(current.ticket.toString());
            current = current.next;
        }
    }
    // Merges two sorted lists by comparing their heads and putting the smaller one first.
    private Node merge(Node a, Node b) {
        if (a == null) {
            return b;
        }
        if (b == null) {
            return a;
        }
        if (a.ticket.getShowTime().compareTo(b.ticket.getShowTime()) <= 0) {
            a.next = merge(a.next, b);
            return a;
        }
        else  {
            b.next = merge(a, b.next);
            return b;
        }
    }
    // fast moves two steps and slow moves one; when fast reaches the end, slow is in the middle.
    private Node getMiddle(Node head) {
        if (head == null) {
            return null;
        }
        Node fast = head;
        Node slow = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    // Splits the list in half; skipping mid.next = null leaves the left half attached and causes an infinite loop.
    private Node mergeSort(Node head) {
        if (head == null) {
            return null;
        }
        if (head.next == null) {
            return head;
        }
        Node mid = getMiddle(head);
        Node secondHalf = mid.next;
        mid.next = null;
        Node left = mergeSort(head);
        Node right = mergeSort(secondHalf);
        return merge(left, right);
    }
    // Updates head because sorting can change the first node.
    public void sortByShowTime() {
        head = mergeSort(head);
    }
}
