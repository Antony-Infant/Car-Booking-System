public class Customer {
    private int customerId;
    private char pickup;
    private char drop;
    private int pickupTime;
    private boolean bookStatus;

    Customer(int id,char pickup,char drop,int pickupTime){
        this.customerId = id;
        this.pickup = pickup;
        this.drop = drop;
        this.pickupTime =pickupTime;
    }

    public boolean isBookStatus() {
        return bookStatus;
    }

    public int getCustomerId(){
        return customerId;
    }

    public char getPickup(){
        return pickup;
    }

    public char getDrop(){
        return drop;
    }

    public int getPickupTime(){
        return pickupTime;
    }
}
