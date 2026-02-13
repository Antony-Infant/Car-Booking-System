public class Main {
    public static void main(String[] args) {

        BookingSystem system =new BookingSystem(4);

        Customer c1 = new Customer(1,'B','C',9);
        Customer c2 = new Customer(2,'A','C',10);
        Customer c3 = new Customer(3,'C','D',12);
        Customer c4 = new Customer(4,'B','D',14);
        Customer c5 = new Customer(5,'A','D',14);


        system.bookTaxi(c1);
        system.bookTaxi(c2);
        system.bookTaxi(c3);
        system.bookTaxi(c4);
        system.bookTaxi(c5);




        system.displayTaxi();


    }

}