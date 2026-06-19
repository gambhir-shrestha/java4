class Ticket {
    protected String ticketNumber;
    protected double price;
    private static int ticketCounter = 1000;
    
    public Ticket(double price) {
        this.ticketNumber = "T" + ticketCounter++;
        this.price = price;
    }
    
    public void generateTicket() {
        System.out.println("Ticket Number: " + ticketNumber);
        System.out.println("Price: $" + price);
    }
    
    public String getTicketNumber() {
        return ticketNumber;
    }
}
class BusTicket extends Ticket {
    private String seatNumber;
    
    public BusTicket(double price, String seatNumber) {
        super(price);
        this.seatNumber = seatNumber;
    }
    
    @Override
    public void generateTicket() {
        System.out.println("=== BUS TICKET ===");
        System.out.println("Ticket: " + ticketNumber);
        System.out.println("Seat: " + seatNumber);
        System.out.println("Fare: $" + price);
        System.out.println("Boarding: Gate B - Platform 3");
        System.out.println("Thank you for traveling with us!");
    }
}
class TrainTicket extends Ticket {
    private String coachType;
    
    public TrainTicket(double price, String coachType) {
        super(price);
        this.coachType = coachType;
    }
    
    @Override
    public void generateTicket() {
        System.out.println("=== TRAIN TICKET ===");
        System.out.println("Ticket: " + ticketNumber);
        System.out.println("Coach: " + coachType);
        System.out.println("Fare: $" + price);
        System.out.println("Platform: 5");
        System.out.println("Have a pleasant journey!");
    }
}
class FlightTicket extends Ticket {
    private String boardingGate;
    
    public FlightTicket(double price, String boardingGate) {
        super(price);
        this.boardingGate = boardingGate;
    }
    
    @Override
    public void generateTicket() {
        System.out.println("=== FLIGHT TICKET ===");
        System.out.println("Ticket: " + ticketNumber);
        System.out.println("Gate: " + boardingGate);
        System.out.println("Fare: $" + price);
        System.out.println("Boarding: 30 minutes before departure");
        System.out.println("Thank you for flying with us!");
    }
}
public class TicketSystem {
    public static void main(String[] args) {
        Ticket[] tickets = {
            new BusTicket(25.50, "A-12"),
            new TrainTicket(45.00, "First Class"),
            new FlightTicket(350.00, "D-7")
        };
        
        System.out.println("🎫 Transport Ticket System 🎫\n");
        for (Ticket ticket : tickets) {
            ticket.generateTicket();
            System.out.println();
        }
    }
}