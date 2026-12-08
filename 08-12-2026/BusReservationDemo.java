import java.util.concurrent.CountDownLatch;

class BusReservation {

    boolean seatBooked = false;

    void bookSeatWithoutSync(String customer,
                             CountDownLatch start) {

        try {
            start.await();

            if (!seatBooked) {
                System.out.println(customer +
                    " is booking the seat...");

                Thread.sleep(100);

                seatBooked = true;

                System.out.println(customer +
                    " booked the seat successfully.");
            } else {
                System.out.println(customer +
                    " failed. Seat already booked.");
            }

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    synchronized void bookSeatWithSync(String customer,
                                       CountDownLatch start) {

        try {
            start.await();

            if (!seatBooked) {
                System.out.println(customer +
                    " is booking the seat...");

                Thread.sleep(100);

                seatBooked = true;

                System.out.println(customer +
                    " booked the seat successfully.");
            } else {
                System.out.println(customer +
                    " failed. Seat already booked.");
            }

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class BusReservationDemo {

    public static void main(String[] args)
            throws InterruptedException {

        BusReservation bus = new BusReservation();

        CountDownLatch start = new CountDownLatch(1);

        System.out.println("WITHOUT SYNCHRONIZATION");

        Thread t1 = new Thread(() ->
            bus.bookSeatWithoutSync("Customer 1", start));

        Thread t2 = new Thread(() ->
            bus.bookSeatWithoutSync("Customer 2", start));

        t1.start();
        t2.start();

        start.countDown();

        t1.join();
        t2.join();

        System.out.println("\nWITH SYNCHRONIZATION");

        bus.seatBooked = false;

        CountDownLatch start2 = new CountDownLatch(1);

        Thread t3 = new Thread(() ->
            bus.bookSeatWithSync("Customer 1", start2));

        Thread t4 = new Thread(() ->
            bus.bookSeatWithSync("Customer 2", start2));

        t3.start();
        t4.start();

        start2.countDown();

        t3.join();
        t4.join();
    }
}
