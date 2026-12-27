package Task_4;

import Task_1.Ticket;
import Task_2.SeatRequest;
import Task_3.CancellationRecord;

public class Main {
    public static void main(String[] args) {

        // Cinema System object
        CinemaSystem cinemaSystem = new CinemaSystem();

        // 10 ticket objects from Ticket class
        Ticket ticket1 = new Ticket(123, "Ali", "Godzilla", "123", "13:30");
        Ticket ticket2 = new Ticket(456, "Merve", "Extraction 2", "456", "12:00");
        Ticket ticket3 =  new Ticket(789, "Mert", "Apex", "789", "15:45");
        Ticket ticket4 = new Ticket(159, "Deniz", "Ghost Rider", "159", "10:30");
        Ticket ticket5 = new Ticket(357, "Buse", "Kung Fu Panda", "357", "17:30");
        Ticket ticket6 = new Ticket(147, "Abrar", "Zodiac", "147", "15:30");
        Ticket ticket7 = new Ticket(258, "Hayati", "Oblivion", "258", "17:15");
        Ticket ticket8 = new Ticket(369, "Selvet", "Alive",  "369", "16:15");
        Ticket ticket9 = new Ticket(943, "Said", "Resident Evil", "943", "12:15");
        Ticket ticket10 = new Ticket(761, "Ferzan", "Space Travelers",  "761", "14:00");

        // Adds the tickets to the linked list
        System.out.println("Adding 10 Tickets...");
        cinemaSystem.addTicket(ticket1);
        cinemaSystem.addTicket(ticket2);
        cinemaSystem.addTicket(ticket3);
        cinemaSystem.addTicket(ticket4);
        cinemaSystem.addTicket(ticket5);
        cinemaSystem.addTicket(ticket6);
        cinemaSystem.addTicket(ticket7);
        cinemaSystem.addTicket(ticket8);
        cinemaSystem.addTicket(ticket9);
        cinemaSystem.addTicket(ticket10);

        // 5 request objects from SeatRequest class
        SeatRequest request1 = new SeatRequest(123, "Iron Man", 1000L);
        SeatRequest request2 = new SeatRequest(456, "Golden Fish", 2000L);
        SeatRequest request3 = new SeatRequest(789, "Avengers 1", 3000L);
        SeatRequest request4 = new SeatRequest(159, "Transformers 1", 4000L);
        SeatRequest request5 = new SeatRequest(357, "Ghost Rider", 5000L);

        // Adds the seats to the queue
        System.out.println("Adding 5 Seat Requests...");
        cinemaSystem.addSeatRequest(request1);
        cinemaSystem.addSeatRequest(request2);
        cinemaSystem.addSeatRequest(request3);
        cinemaSystem.addSeatRequest(request4);
        cinemaSystem.addSeatRequest(request5);

        // 2 cancellation record objects from CancellationRecord class
        CancellationRecord record1 = new CancellationRecord(123, "Ali", 1000L);
        CancellationRecord record2 = new CancellationRecord(456, "Merve", 2000L);

        // Adds the records
        System.out.println("Adding 2 Cancellations...");
        cinemaSystem.addCancellationRecord(record1);
        cinemaSystem.addCancellationRecord(record2);

        // Process 4 requests
        System.out.println("Processing 4 waiting customers:");
        cinemaSystem.processWaitingCustomer();
        cinemaSystem.processWaitingCustomer();
        cinemaSystem.processWaitingCustomer();
        cinemaSystem.processWaitingCustomer();

        // Print final system state
        cinemaSystem.printSystemState();

        // Prints the sorted tickets
        System.out.println("--------------- Sorted Tickets (by Show Time) ---------------");
        cinemaSystem.printSortedTickets();
    }
}
