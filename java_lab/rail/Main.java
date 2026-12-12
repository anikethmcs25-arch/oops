package java_lab.rail;

import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

class Reservation {
    boolean seats[] = new boolean[6];

    void reserveSeat(int seatNo)
            throws SeatAlreadyBookedException {

        if (seatNo < 1 || seatNo > 5) {
            throw new IllegalArgumentException(
                "Invalid seat number!");
        }

        if (seats[seatNo]) {
            throw new SeatAlreadyBookedException(
                "Seat already booked!");
        }

        seats[seatNo] = true;

        System.out.println("Seat " + seatNo +
                           " booked successfully!");
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("Name: Aniketh M");
        System.out.println("USN: 1WN25CS41");

        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            System.out.print("\nEnter Seat Number (1-5): ");
            int seat = sc.nextInt();

            r.reserveSeat(seat);
        }

        catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }

        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        catch (java.util.InputMismatchException e) {
            System.out.println("Incorrect input! Enter a number.");
        }

        finally {
            System.out.println("Transaction Completed.");
        }

        sc.close();
    }
}
