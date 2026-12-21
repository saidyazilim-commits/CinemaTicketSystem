package Task_1;

public class Main {
    public static void main(String[] args) {
        // Declare Ticket objects
        Ticket t1 = new Ticket(0, "Ali", "Godzilla", "A01", "10:10");
        Ticket t2 = new Ticket(1, "Zeynep", "Godzilla", "A02", "10:10");
        Ticket t3 = new Ticket(2, "Mahmut", "The Walking Dead", "A01", "15:30");
        Ticket t4 = new Ticket(3, "Deniz", "The Walking Dead", "A02", "15:30");
        Ticket t5 = new Ticket(4, "Buse", "The Suits", "A01", "12:00");
        // Declare a Ticket list
        TicketList list = new TicketList();

        // Add all tickets in the list
        list.addTicket(t1);
        list.addTicket(t2);
        list.addTicket(t3);
        list.addTicket(t4);
        list.addTicket(t5);

        // Arbitrarily remove one ticket by id
        list.removeTicket(2);
        System.out.println("The ticket is removed.");

        // Arbitrarily search for one ticket by id
        System.out.println("\nThe ticket found: ");
        System.out.print(list.findTicket(1));

        // Display the list
        System.out.println("\nTicket list: \n");
        list.printList();
    }
}
// Question: Explain why a Linked List may be appropriate for dynamically changing reservations.
// A linked list fits fluctuating reservations by allocating nodes dynamically without fixed capacity or array resizing,
// and it avoids element shifts on updates