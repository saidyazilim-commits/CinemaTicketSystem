package Task_4;
// All imports from Tasks 1-2-3
import Task_1.Ticket;
import Task_1.TicketList;

import Task_2.SeatRequest;
import Task_2.SeatQueue;

import Task_3.CancellationRecord;
import Task_3.CancellationStack;



public class CinemaSystem {
    /* Attributes:
    * cancellationStack :  A stack for canceled records
    * seatQueue : A queue for requested seats
    * ticketList : A ticket list
    */
    private CancellationStack cancellationStack;
    private SeatQueue seatQueue;
    private TicketList ticketList;

    // A constructor to construct an object from this class
    public CinemaSystem() {
        cancellationStack = new CancellationStack();
        seatQueue = new SeatQueue();
        ticketList = new TicketList();
    }

    // To process a customer in a queue by checking if null or no
    public void processWaitingCustomer() {
        SeatRequest request = seatQueue.dequeue();
        if (request == null) {
            System.out.println("Waiting customer not found");
        }
        else {
            System.out.println("The customer " + request.getCustomerId() + " is served for the movie " + request.getMovieName());
        }
    }

    // Add a ticket to a ticket list
    public void addTicket(Ticket ticket) {
        ticketList.addTicket(ticket);
    }
    // Enqueue a seat request to a queue
    public void addSeatRequest(SeatRequest seatRequest) {
        seatQueue.enqueue(seatRequest);
    }
    // Push a cancellation record to a stack
    public void addCancellationRecord(CancellationRecord cancellationRecord) {
        cancellationStack.push(cancellationRecord);
    }

    // Prints the ticket list
    public void printTickets() {
        ticketList.printList();
    }
    // Prints the seat request queue
    public void printQueue() {
        seatQueue.printQueue();
    }
    // Prints the cancellation record stack
    public void printStack() {
        cancellationStack.printStack();
    }

    // Prints methods for all the data structure parts (Linked list, Queue, Stack).
    public void printSystemState() {
        System.out.println("--------------- Tickets ---------------");
        printTickets();
        System.out.println();
        System.out.println("--------------- Seats ---------------");
        printQueue();
        System.out.println();
        System.out.println("--------------- Cancellations ---------------");
        printStack();
    }

    // Prints the sorted ticketList by using Merge Sort
    public void printSortedTickets() {
        ticketList.sortByShowTime();
        ticketList.printList();
    }

}
