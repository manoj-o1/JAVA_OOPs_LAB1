
class BusReservation {
    int availableSeats = 1;

    void bookSeatWithoutSync(String customer) {
        if (availableSeats > 0) {
            System.out.println(customer + " is trying to book a seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            availableSeats--;
            System.out.println(customer + " successfully booked the seat.");
        } else {
            System.out.println(customer + " failed to book. No seats available.");
        }
    }

    synchronized void bookSeatWithSync(String customer) {
        if (availableSeats > 0) {
            System.out.println(customer + " is trying to book a seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            availableSeats--;
            System.out.println(customer + " successfully booked the seat.");
        } else {
            System.out.println(customer + " failed to book. No seats available.");
        }
    }
}

public class lab7_busreservation {
    public static void main(String[] args) {
        System.out.println("NAME : K C Manoj");
        System.out.println("USN : 1WN25CS103");


        System.out.println("Without Synchronization:");

        BusReservation bus1 = new BusReservation();

        Thread t1 = new Thread(() ->
            bus1.bookSeatWithoutSync("Customer 1"));

        Thread t2 = new Thread(() ->
            bus1.bookSeatWithoutSync("Customer 2"));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nWith Synchronization:");

        BusReservation bus2 = new BusReservation();

        Thread t3 = new Thread(() ->
            bus2.bookSeatWithSync("Customer 1"));

        Thread t4 = new Thread(() ->
            bus2.bookSeatWithSync("Customer 2"));

        t3.start();
        t4.start();
    }
}
