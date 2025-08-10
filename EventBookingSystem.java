import java.util.*;

public class EventBookingSystem {
    private static final Scanner sc = new Scanner(System.in);
    private static final Map<String, List<Ticket>> userBookings = new HashMap<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n🎫 Event Booking System 🎫");
            System.out.println("1. Book Ticket");
            System.out.println("2. View My Bookings");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> bookTicket();
                case 2 -> viewBookings();
                case 3 -> cancelTicket();
                case 4 -> {
                    System.out.println("Thank you for using Event Booking System.");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void bookTicket() {
        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        System.out.print("Enter event name: ");
        String event = sc.nextLine();

        System.out.print("Enter number of seats: ");
        int seats = sc.nextInt();

        double pricePerSeat = 200.0;
        double total = pricePerSeat * seats;

        Ticket ticket = new Ticket(event, seats, total);

        userBookings.putIfAbsent(email, new ArrayList<>());
        userBookings.get(email).add(ticket);

        System.out.println("✅ Booking successful!");
        System.out.println(ticket);
    }

    private static void viewBookings() {
        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        List<Ticket> bookings = userBookings.get(email);

        if (bookings == null || bookings.isEmpty()) {
            System.out.println("❌ No bookings found.");
        } else {
            System.out.println("📄 Your Bookings:");
            for (Ticket t : bookings) {
                System.out.println(t);
            }
        }
    }

    private static void cancelTicket() {
        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        List<Ticket> bookings = userBookings.get(email);
        if (bookings == null || bookings.isEmpty()) {
            System.out.println("❌ No bookings found to cancel.");
            return;
        }

        System.out.print("Enter Ticket ID to cancel: ");
        int ticketId = sc.nextInt();

        boolean removed = bookings.removeIf(t -> t.getTicketId() == ticketId);

        if (removed) {
            System.out.println("✅ Ticket cancelled successfully.");
        } else {
            System.out.println("❌ Ticket ID not found.");
        }
    }
}
