import java.util.ArrayList;
import java.util.List;

public class BookingSystem {

    private List<Taxi> taxis;
    private int taxiCount;
    private int bookingId = 1;

    BookingSystem(int taxiCount){
        this.taxiCount =taxiCount;
        taxis = new ArrayList<>();
        for (int i=1;i<=taxiCount;i++){
            taxis.add(new Taxi(i));
        }
    }


    Taxi findTaxi(Customer customer){
        List<Taxi> freeTaxis = new ArrayList<>();
        for (Taxi taxi:taxis){
            if(taxi.isFree(customer.getPickup(),customer.getPickupTime())){
                freeTaxis.add(taxi);
            }
        }

        if (freeTaxis.isEmpty())
            return null;

        int minimumDistance = Integer.MAX_VALUE;
        for (Taxi taxi:freeTaxis){
            int distance = Math.abs(customer.getPickup() - taxi.getCurrentLocation());
            if (distance<minimumDistance)
                minimumDistance=distance;
        }

        List<Taxi> nearMe = new ArrayList<>();

        for (Taxi taxi:freeTaxis){
            int distance = Math.abs(customer.getPickup() - taxi.getCurrentLocation());
            if (distance==minimumDistance)
                nearMe.add(taxi);
        }

        Taxi assignedTaxi = nearMe.get(0);
        for (Taxi taxi:nearMe){
            if (taxi.getEarnings()<assignedTaxi.getEarnings())
                assignedTaxi=taxi;
        }

        return assignedTaxi;
    }

    void bookTaxi(Customer customer){

        Taxi taxi = findTaxi(customer);
        if (taxi==null)
            System.out.println("Taxi Not Found!");

        int charges=0;

        int distance = Math.abs(customer.getPickup()-customer.getDrop());
        distance*=15;
        charges+=100;
        distance-=5;
        charges+= distance*10;

        taxi.setEarnings(charges);

        int dropTime = customer.getPickupTime(); ;
        dropTime += Math.abs(customer.getPickup()-customer.getDrop());

        taxi.setAvailableAt(dropTime);
        taxi.setCurrentLocation(customer.getDrop());

        Booking booking = new Booking(bookingId,customer,dropTime,charges);
        bookingId++;
        taxi.setBookings(booking);

    }

    void displayTaxi(){
        System.out.println();
        System.out.println();
        for(Taxi t: taxis){
            System.out.println("Taxi-"+t.getTaxiId()+ " Earnings: "+t.getEarnings());
            System.out.println("Booking Id	Customer Id	From	To	Pickup Time	Drop Time	Charges");
            for(Booking b: t.getBookings()){
                System.out.println(b.getBookingId()+"		"+b.getCustomerId()
                        +"		"+b.getPickup()+"		"+b.getDrop()
                        +"		"+b.getPickupTime()+"		"+b.getDropTime()+"		"
                        +b.getCharges());
            }
            System.out.println();
        }
    }

    void cancelTaxi(Customer customer){
        Taxi taxi = findTaxi(customer);
        int charges=0;
        int distance = Math.abs(customer.getPickup()-customer.getDrop());
        distance*=15;
        charges+=100;
        distance-=5;
        charges+= distance*-10;

        taxi.setCurrentLocation(customer.);
        taxi.setEarnings(charges);
        taxi.setAvailableAt(dropTime);

    }

}
