


class PayementService {
    public void makePayement(String accountId, double amount) {
        System.out.println("Making payment of " + amount + " for account " + accountId);
    }
}

class SeatReservationService {
    public void reserveSeat(String movieId, String seatNumber) {
        System.out.println("Seat " + seatNumber + " reserved for movie " + movieId);
    }
}

class NotificationService {
    public void sendBookingConfirmation(String userEmail) {
        System.out.println("Sending booking confirmation to: " + userEmail);
    }
}

class LoyaltyPointsService {
    public void addLoyaltyPoints(String accountId, double points) {
        System.out.println("Adding loyalty points for account " + accountId + " based on amount " + points);
    }
}

class TicketService {
    public void generateTicket(String movieId, String seatNumber) {
        System.out.println("Generating ticket for movie " + movieId + " and seat " + seatNumber);
    }
}


class MovieBookingFacade {
    private PayementService payementService;
    private SeatReservationService seatReservationService;
    private NotificationService notificationService;
    private LoyaltyPointsService loyaltyPointsService;
    private TicketService ticketService;

    public MovieBookingFacade() {
        this.payementService = new PayementService();
        this.seatReservationService = new SeatReservationService();
        this.notificationService = new NotificationService();
        this.loyaltyPointsService = new LoyaltyPointsService();
        this.ticketService = new TicketService();
    }

    public void bookMovieTicket(String accountId, String movieId, String seatNumber, double amount, String userEmail) {
        payementService.makePayement(accountId, amount);
        seatReservationService.reserveSeat(movieId, seatNumber);
        ticketService.generateTicket(movieId, seatNumber);
        loyaltyPointsService.addLoyaltyPoints(accountId, amount);
        notificationService.sendBookingConfirmation(userEmail);

        System.out.println("Movie ticket booking completed successfully!");
    }
}


public class Main {
    public static void main(String[] args) {
        MovieBookingFacade movieBookingFacade = new MovieBookingFacade();
        movieBookingFacade.bookMovieTicket("12345", "MOV123", "A1", 15.0, "user@example.com");
    }
}