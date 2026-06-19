class Ticket {
    String ticketNumber;
    double price;

    Ticket(String ticketNumber, double price) {
        this.ticketNumber = ticketNumber;
        this.price = price;
    }

    void generateTicket() {
        System.out.println("Ticket No: " + ticketNumber + ", Price: " + price);
    }
}

class BusTicket extends Ticket {
    int seatNumber;

    BusTicket(String ticketNumber, double price, int seatNumber) {
        super(ticketNumber, price);
        this.seatNumber = seatNumber;
    }

    void generateTicket() {
        System.out.println("Bus Ticket No: " + ticketNumber + ", Price: " + price + ", Seat: " + seatNumber);
    }
}

class TrainTicket extends Ticket {
    String coachType;

    TrainTicket(String ticketNumber, double price, String coachType) {
        super(ticketNumber, price);
        this.coachType = coachType;
    }

    void generateTicket() {
        System.out.println("Train Ticket No: " + ticketNumber + ", Price: " + price + ", Coach: " + coachType);
    }
}

class FlightTicket extends Ticket {
    String boardingGate;

    FlightTicket(String ticketNumber, double price, String boardingGate) {
        super(ticketNumber, price);
        this.boardingGate = boardingGate;
    }

    void generateTicket() {
        System.out.println("Flight Ticket No: " + ticketNumber + ", Price: " + price + ", Gate: " + boardingGate);
    }
}

public class TicketSystem {
    public static void main(String[] args) {
        Ticket[] tickets = new Ticket[3];
        tickets[0] = new BusTicket("BUS001", 300, 14);
        tickets[1] = new TrainTicket("TRN002", 1200, "AC Chair Car");
        tickets[2] = new FlightTicket("FLT003", 8500, "Gate 12");

        for (int i = 0; i < tickets.length; i++) {
            tickets[i].generateTicket();
        }
    }
}
