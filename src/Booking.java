public class Booking {
    private int bookingId = 0;
    private Customer customer;
    private int charges;
    private int dropTime;

    Booking(int id,Customer customer,int dropTime,int charges){
        this.bookingId = id;
        this.dropTime = dropTime;
        this.charges = charges;
        this.customer = customer;

    }

    public int getBookingId() {
        return bookingId;
    }

    public int getCustomerId(){
        return customer.getCustomerId();
    }

    public char getPickup(){
        return customer.getPickup();
    }

    public char getDrop(){
        return customer.getDrop();
    }

    public int getCharges(){
        return charges;
    }

    public int getDropTime() {
        return dropTime;
    }

    public int getPickupTime(){
        return customer.getPickupTime();
    }
}
