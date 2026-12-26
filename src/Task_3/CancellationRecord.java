package Task_3;

public class CancellationRecord {
    /*
    * ticketId (int) : The id of the ticket.
    * customerName (String) : Customer's name who canceled the ticket.
    * cancellationTime (long) :  The time when the ticket is canceled.
    */
    private int ticketId;
    private String customerName;
    private long cancellationTime;

    // A constructor to construct an object from this class
    public CancellationRecord(int ticketId, String customerName, long cancellationTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.cancellationTime = cancellationTime;
    }

    // Getter methods to access the private data indirectly
    public int getTicketId() {return ticketId;}
    public String getCustomerName() {return customerName;}
    public long getCancellationTime() {return cancellationTime;}

    // Override toString method to print information
    @Override
    public String toString() {
        return "ticket id: " + ticketId + "\ncustomer name: " + customerName + "\ncancellation time: " + cancellationTime + "\n";
    }
}
