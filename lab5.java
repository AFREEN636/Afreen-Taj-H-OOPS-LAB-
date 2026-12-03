
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean seats[] = new boolean[10];

    void reserveSeat(int seatNumber)
            throws SeatAlreadyBookedException {

        if (seatNumber < 1 || seatNumber > 10) {
            throw new IllegalArgumentException(
                "Invalid seat number! Enter between 1 and 10."
            );
        }

        if (seats[seatNumber - 1]) {
            throw new SeatAlreadyBookedException(
                "Seat Already Booked Exception!"
            );
        }

        seats[seatNumber - 1] = true;
        System.out.println("Seat " + seatNumber +
                           " reserved successfully.");
    }
}

public class RailwayReservation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            System.out.print("Enter number of reservations: ");
            int n = sc.nextInt();

            for (int i = 1; i <= n; i++) {
                System.out.print("Enter seat number (1-10): ");
                int seatNumber = sc.nextInt();

                try {
                    r.reserveSeat(seatNumber);
                }
                catch (SeatAlreadyBookedException e) {
                    System.out.println(e.getMessage());
                }
                catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
        catch (java.util.InputMismatchException e) {
            System.out.println(
                "Incorrect input! Please enter numbers only."
            );
        }
        finally {
            System.out.println("Transaction completed.");
            sc.close();
        }
    }
}
