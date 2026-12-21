package Task_2;

public class Main {
    public static void main(String[] args) {

        // Declare 8 seat requests
        SeatRequest sr1 = new SeatRequest(123, "Godzilla", 1000L);
        SeatRequest sr2 = new SeatRequest(456, "Rebel Ridge", 2000L);
        SeatRequest sr3 = new SeatRequest(789, "Killer Machine", 3000L);
        SeatRequest sr4 = new SeatRequest(147, "The Last House", 4000L);
        SeatRequest sr5 = new SeatRequest(258, "Rampage", 5000L);
        SeatRequest sr6 = new SeatRequest(369, "Venom: Poisonous Rage", 6000L);
        SeatRequest sr7 = new SeatRequest(159, "Transformers", 7000L);
        SeatRequest sr8 = new SeatRequest(357, "A Quiet Place", 8000L);

        // Declare one seat queue to keep the requests
        SeatQueue seatQueue = new SeatQueue();

        // Add all requests to the queue -> enqueue()
        seatQueue.enqueue(sr1);
        seatQueue.enqueue(sr2);
        seatQueue.enqueue(sr3);
        seatQueue.enqueue(sr4);
        seatQueue.enqueue(sr5);
        seatQueue.enqueue(sr6);
        seatQueue.enqueue(sr7);
        seatQueue.enqueue(sr8);

        // Check the size of the queue
        System.out.println("The size is: " + seatQueue.size());

        // Remove 3 requests from the queue -> dequeue()
        System.out.println("\nThe request " + seatQueue.dequeue() + " is removed.");
        System.out.println("The size is: " + seatQueue.size());
        System.out.println("\nThe request " + seatQueue.dequeue() + " is removed.");
        System.out.println("The size is: " + seatQueue.size());
        System.out.println("\nThe request " + seatQueue.dequeue() + " is removed.");
        System.out.println("The size is: " + seatQueue.size());

        // Print the remaining of the queue
        System.out.println("\nThe Remaining Queue: ");
        seatQueue.printQueue();
    }
}