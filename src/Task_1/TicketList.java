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
}
