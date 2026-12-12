package java_lab.busres;

class BusReservation {
    boolean seatBooked = false;

    // Without synchronization
    void bookWithoutSync(String name) {
        if (!seatBooked) {
            System.out.println(name + " is booking the seat...");

            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e);
            }

            seatBooked = true;
            System.out.println(name + " booked the seat successfully");
        } else {
            System.out.println(name + " failed. Seat already booked");
        }
    }

    // With synchronization
    synchronized void bookWithSync(String name) {
        if (!seatBooked) {
            System.out.println(name + " is booking the seat...");

            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e);
            }

            seatBooked = true;
            System.out.println(name + " booked the seat successfully");
        } else {
            System.out.println(name + " failed. Seat already booked");
        }
    }

    void reset() {
        seatBooked = false;
    }
}

public class busres {
    public static void main(String[] args) {

        System.out.println("Name: Aniketh M");
        System.out.println("USN: 1WN25CS41");

        BusReservation bus = new BusReservation();

        System.out.println("\nWITHOUT SYNCHRONIZATION:");

        Thread t1 = new Thread(() ->
            bus.bookWithoutSync("Customer 1"));

        Thread t2 = new Thread(() ->
            bus.bookWithoutSync("Customer 2"));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception e) {
            System.out.println(e);
        }

        bus.reset();

        System.out.println("\nWITH SYNCHRONIZATION:");

        Thread t3 = new Thread(() ->
            bus.bookWithSync("Customer 1"));

        Thread t4 = new Thread(() ->
            bus.bookWithSync("Customer 2"));

        t3.start();
        t4.start();
    }
}
