
import java.util.Scanner;

class BusReservation {

    int availableSeats;

    BusReservation(int seats) {
        availableSeats = seats;
    }

    void bookSeat(String customer) {
        if (availableSeats > 0) {
            System.out.println(customer + " is trying to book a seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            availableSeats--;
            System.out.println(customer + " successfully booked a seat.");
            System.out.println("Available seats: " + availableSeats);
        } else {
            System.out.println(customer + " failed. No seats available.");
        }
    }

    synchronized void bookSeatSync(String customer) {
        if (availableSeats > 0) {
            System.out.println(customer + " is trying to book a seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            availableSeats--;
            System.out.println(customer + " successfully booked a seat.");
            System.out.println("Available seats: " + availableSeats);
        } else {
            System.out.println(customer + " failed. No seats available.");
        }
    }
}

class Customer extends Thread {

    BusReservation bus;
    boolean sync;

    Customer(BusReservation bus, String name, boolean sync) {
        super(name);
        this.bus = bus;
        this.sync = sync;
    }

    public void run() {
        if (sync) {
            bus.bookSeatSync(getName());
        } else {
            bus.bookSeat(getName());
        }
    }
}

public class BusReservationDemo {

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of available seats: ");
        int seats = sc.nextInt();

        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();

        System.out.println("\nWITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation(seats);
        Customer[] c1 = new Customer[n];

        for (int i = 0; i < n; i++) {
            c1[i] = new Customer(bus1, "Customer " + (i + 1), false);
        }

        for (int i = 0; i < n; i++) {
            c1[i].start();
        }

        for (int i = 0; i < n; i++) {
            c1[i].join();
        }

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation(seats);
        Customer[] c2 = new Customer[n];

        for (int i = 0; i < n; i++) {
            c2[i] = new Customer(bus2, "Customer " + (i + 1), true);
        }

        for (int i = 0; i < n; i++) {
            c2[i].start();
        }

        for (int i = 0; i < n; i++) {
            c2[i].join();
        }

        sc.close();
    }
}
