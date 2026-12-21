package Task_2;

public class SeatRequest {
    /*
    * customerId  (int)    : ID of the customer requesting a seat.
    * movieName   (String) : Movie name of the request seat.
    * requestTime (long)   : Timestamp of the request.
    */
    private int customerId;
    private String movieName;
    private long requestTime;

    // A constructor to construct an object from this class
    public SeatRequest(int customerId, String movieName, long requestTime) {
        this.customerId = customerId;
        this.movieName = movieName;
        this.requestTime = requestTime;
    }

    // Getter methods to access the private data indirectly
    public int getCustomerId() {return customerId;}
    public String getMovieName() {return movieName;}
    public long getRequestTime() {return requestTime;}

    // Override toString method to print information
    @Override
    public String toString() {
        return "Customer Id: " + customerId + ", Movie Name: " + movieName + ", Request Time: " + requestTime;
    }
}
