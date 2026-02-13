import java.util.ArrayList;
import java.util.List;

public class Taxi {
    private int taxiId;
    private char currentLocation;
    private int availableAt;
    private int earnings;
    private List<Booking> bookings;

    Taxi(int id){
        bookings = new ArrayList<>();
        this.taxiId = id;
        this.currentLocation = 'A';
        this.availableAt=0;
        this.earnings=0;
    }

    public boolean isFree(char pickup,int pickupTime){
        if (availableAt<=pickup)
            return true;
        return false;
    }

    public int getTaxiId() {
        return taxiId;
    }

    public List<Booking> getBookings(){
        return bookings;
    }

    public void setBookings(Booking booking){
        bookings.add(booking);
    }

    public char getCurrentLocation() {
        return currentLocation;
    }

    public int getEarnings() {
        return earnings;
    }

    public void setEarnings(int earnings) {
        this.earnings += earnings;
    }

    public void setAvailableAt(int availableAt) {
        this.availableAt = availableAt;
    }

    public void setCurrentLocation(char currentLocation) {
        this.currentLocation = currentLocation;
    }


}
