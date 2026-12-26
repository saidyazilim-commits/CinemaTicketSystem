package Task_1;

public class Ticket {
    private int ticketId;
    private String customerName;
    private String movieName;
    private String seatNumber;
    private String showTime;

    public Ticket(int ticketId, String customerName, String movieName, String seatNumber, String showTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.showTime = showTime;
    }
    @Override
    public String toString() {
        String result = "Ticket Id: " + ticketId + "\n"
                + "Customer Name: " + customerName + "\n"
                + "Movie Name: " + movieName + "\n"
                + "Seat Number: " + seatNumber + "\n"
                + "Show Time: " + showTime + "\n";
        return result;
    }

    int getTicketId() {return ticketId;}
    public String getCustomerName() {return customerName;}
    public String getMovieName() {return movieName;}
    public String getSeatNumber() {return seatNumber;}
    public String getShowTime() {return showTime;}

}
