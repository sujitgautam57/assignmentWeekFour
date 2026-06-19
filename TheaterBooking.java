class Seat {
    private int seatNumber;
    private boolean booked;

    Seat(int seatNumber) {
        this.seatNumber = seatNumber;
        this.booked = false;
    }

    int getSeatNumber() {
        return seatNumber;
    }

    void bookSeat() {
        booked = true;
        System.out.println("Seat " + seatNumber + " booked.");
    }
}

class RegularSeat extends Seat {
    RegularSeat(int seatNumber) {
        super(seatNumber);
    }

    void bookSeat() {
        System.out.println("Regular seat " + getSeatNumber() + " booked anytime, no extra charge.");
    }
}

class PremiumSeat extends Seat {
    private double luxuryTax;
    private double snackCost;

    PremiumSeat(int seatNumber, double luxuryTax, double snackCost) {
        super(seatNumber);
        this.luxuryTax = luxuryTax;
        this.snackCost = snackCost;
    }

    void bookSeat() {
        double total = luxuryTax + snackCost;
        System.out.println("Premium seat " + getSeatNumber() + " booked with snack included. Extra charge: " + total);
    }
}

public class TheaterBooking {
    public static void main(String[] args) {
        Seat seat1 = new RegularSeat(12);
        Seat seat2 = new PremiumSeat(1, 50, 150);

        seat1.bookSeat();
        seat2.bookSeat();
    }
}
