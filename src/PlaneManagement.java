import java.util.Scanner;

/**
 PlaneManagement - Main class for managing plane seat reservations

 @vishmiFernando

 */
public class PlaneManagement {
    // Define seat arrays for each row (0 = available, 1 = sold)
    private static int[] rowA = new int[14]; // Row A: 14 seats
    private static int[] rowB = new int[12]; // Row B: 12 seats
    private static int[] rowC = new int[12]; // Row C: 12 seats
    private static int[] rowD = new int[14]; // Row D: 14 seats

    // Array to store all sold tickets
    private static Ticket[] tickets = new Ticket[50]; // Maximum 50 tickets
    private static int ticketCount = 0; // Keep track of number of tickets sold

    private static Scanner scanner = new Scanner(System.in);


     // Main method - Entry point of the program

    public static void main(String[] args) {
        System.out.println("Welcome to the Plane Management application");

        // Initialize all seats as available (0)
        initializeSeats();

        // Display menu and handle user input
        boolean running = true;
        while (running) {
            displayMenu();
            System.out.print("Please select an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 0:
                    System.out.println("Thank you for using Plane Management System!");
                    running = false;
                    break;
                case 1:
                    buy_seat();
                    break;
                case 2:
                    cancel_seat();
                    break;
                case 3:
                    find_first_available();
                    break;
                case 4:
                    show_seating_plan();
                    break;
                case 5:
                    print_tickets_info();
                    break;
                case 6:
                    search_ticket();
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }


     // Initialize all seats as available (set to 0)

    private static void initializeSeats() {
        // All arrays are initialized to 0 by default in Java
        // This method is here for clarity and future modifications
        for (int i = 0; i < rowA.length; i++) rowA[i] = 0;
        for (int i = 0; i < rowB.length; i++) rowB[i] = 0;
        for (int i = 0; i < rowC.length; i++) rowC[i] = 0;
        for (int i = 0; i < rowD.length; i++) rowD[i] = 0;
    }


     // Display the main menu options

    private static void displayMenu() {
        System.out.println("\n" + "*".repeat(50));
        System.out.println("*                MENU OPTIONS                *");
        System.out.println("*".repeat(50));
        System.out.println("    1) Buy a seat");
        System.out.println("    2) Cancel a seat");
        System.out.println("    3) Find first available seat");
        System.out.println("    4) Show seating plan");
        System.out.println("    5) Print tickets information and total sales");
        System.out.println("    6) Search ticket");
        System.out.println("    0) Quit");
        System.out.println("*".repeat(50));
    }


     // Buy a seat - asks user for row and seat number, validates and books the seat

    private static void buy_seat() {
        System.out.print("Enter row letter (A-D): ");
        String rowInput = scanner.nextLine().toUpperCase();

        // Validate row input
        if (rowInput.length() != 1 || !isValidRow(rowInput.charAt(0))) {
            System.out.println("Invalid row. Please enter A, B, C, or D.");
            return;
        }

        char row = rowInput.charAt(0);

        System.out.print("Enter seat number (1-" + getMaxSeatsForRow(row) + "): ");
        int seatNumber;

        try {
            seatNumber = scanner.nextInt();
            scanner.nextLine(); // Consume newline
        } catch (Exception e) {
            System.out.println("Invalid seat number format.");
            scanner.nextLine(); // Clear invalid input
            return;
        }

        // Validate seat number
        if (!isValidSeat(row, seatNumber)) {
            System.out.println("Invalid seat number for row " + row + ". Please enter 1-" + getMaxSeatsForRow(row));
            return;
        }

        // Check if seat is available
        if (isSeatTaken(row, seatNumber)) {
            System.out.println("Seat " + row + seatNumber + " is already taken.");
            return;
        }

        // Get person information
        System.out.print("Enter passenger name: ");
        String name = scanner.nextLine();

        System.out.print("Enter passenger surname: ");
        String surname = scanner.nextLine();

        System.out.print("Enter passenger email: ");
        String email = scanner.nextLine();

        // Create Person object
        Person person = new Person(name, surname, email);

        // Calculate price based on seat position
        double price = calculateSeatPrice(row, seatNumber);

        // Create Ticket object
        Ticket ticket = new Ticket(row, seatNumber, price, person);

        // Mark seat as sold
        setSeatStatus(row, seatNumber, 1);

        // Add ticket to tickets array
        if (ticketCount < tickets.length) {
            tickets[ticketCount] = ticket;
            ticketCount++;
        }

        // Save ticket to file
        ticket.save();

        System.out.println("Seat " + row + seatNumber + " has been successfully booked for £" + price);
        System.out.println("Ticket saved to file: " + row + seatNumber + ".txt");
    }


     // Cancel a seat - makes a seat available again

    private static void cancel_seat() {
        System.out.print("Enter row letter (A-D): ");
        String rowInput = scanner.nextLine().toUpperCase();

        // Validate row input
        if (rowInput.length() != 1 || !isValidRow(rowInput.charAt(0))) {
            System.out.println("Invalid row. Please enter A, B, C, or D.");
            return;
        }

        char row = rowInput.charAt(0);

        System.out.print("Enter seat number (1-" + getMaxSeatsForRow(row) + "): ");
        int seatNumber;

        try {
            seatNumber = scanner.nextInt();
            scanner.nextLine(); // Consume newline
        } catch (Exception e) {
            System.out.println("Invalid seat number format.");
            scanner.nextLine(); // Clear invalid input
            return;
        }

        // Validate seat number
        if (!isValidSeat(row, seatNumber)) {
            System.out.println("Invalid seat number for row " + row + ". Please enter 1-" + getMaxSeatsForRow(row));
            return;
        }

        // Check if seat is actually taken
        if (!isSeatTaken(row, seatNumber)) {
            System.out.println("Seat " + row + seatNumber + " is already available.");
            return;
        }

        // Mark seat as available
        setSeatStatus(row, seatNumber, 0);

        // Remove ticket from tickets array
        removeTicketFromArray(row, seatNumber);

        System.out.println("Seat " + row + seatNumber + " has been cancelled and is now available.");
    }


     // Task 5: Find first available seat

    private static void find_first_available() {
        // Search in order: A, B, C, D
        char[] rows = {'A', 'B', 'C', 'D'};

        for (char row : rows) {
            int maxSeats = getMaxSeatsForRow(row);
            for (int seat = 1; seat <= maxSeats; seat++) {
                if (!isSeatTaken(row, seat)) {
                    System.out.println("First available seat: " + row + seat);
                    return;
                }
            }
        }

        System.out.println("No seats available.");
    }


     // Task 6: Show seating plan with 'O' for available and 'X' for sold seats

    private static void show_seating_plan() {
        System.out.println("\nSeating Plan:");
        System.out.println("O = Available, X = Sold\n");

        // Row A (14 seats)
        System.out.print("A ");
        for (int i = 0; i < rowA.length; i++) {
            System.out.print(rowA[i] == 0 ? "O" : "X");
        }
        System.out.println();

        // Row B (12 seats) - with space at start
        System.out.print(" B ");
        for (int i = 0; i < rowB.length; i++) {
            System.out.print(rowB[i] == 0 ? "O" : "X");
        }
        System.out.println();

        // Row C (12 seats) - with space at start
        System.out.print(" C ");
        for (int i = 0; i < rowC.length; i++) {
            System.out.print(rowC[i] == 0 ? "O" : "X");
        }
        System.out.println();

        // Row D (14 seats)
        System.out.print("D ");
        for (int i = 0; i < rowD.length; i++) {
            System.out.print(rowD[i] == 0 ? "O" : "X");
        }
        System.out.println();
    }


     // Print information of all tickets sold and calculate total sales

    private static void print_tickets_info() {
        if (ticketCount == 0) {
            System.out.println("No tickets sold yet.");
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("TICKETS SOLD DURING THIS SESSION");
        System.out.println("=".repeat(60));

        double totalSales = 0;

        for (int i = 0; i < ticketCount; i++) {
            if (tickets[i] != null) {
                tickets[i].printTicketInfo();
                totalSales += tickets[i].getPrice();
                System.out.println("-".repeat(40));
            }
        }

        System.out.println("TOTAL SALES: £" + totalSales);
        System.out.println("=".repeat(60));
    }


     // Search for a ticket by row and seat number

    private static void search_ticket() {
        System.out.print("Enter row letter (A-D): ");
        String rowInput = scanner.nextLine().toUpperCase();

        // Validate row input
        if (rowInput.length() != 1 || !isValidRow(rowInput.charAt(0))) {
            System.out.println("Invalid row. Please enter A, B, C, or D.");
            return;
        }

        char row = rowInput.charAt(0);

        System.out.print("Enter seat number (1-" + getMaxSeatsForRow(row) + "): ");
        int seatNumber;

        try {
            seatNumber = scanner.nextInt();
            scanner.nextLine(); // Consume newline
        } catch (Exception e) {
            System.out.println("Invalid seat number format.");
            scanner.nextLine(); // Clear invalid input
            return;
        }

        // Validate seat number
        if (!isValidSeat(row, seatNumber)) {
            System.out.println("Invalid seat number for row " + row + ". Please enter 1-" + getMaxSeatsForRow(row));
            return;
        }

        // Search for ticket
        for (int i = 0; i < ticketCount; i++) {
            if (tickets[i] != null &&
                    tickets[i].getRow() == row &&
                    tickets[i].getSeat() == seatNumber) {
                System.out.println("\nTicket found:");
                tickets[i].printTicketInfo();
                return;
            }
        }

        System.out.println("This seat is available.");
    }

    // Helper methods


     // Check if a row letter is valid (A, B, C, or D)

    private static boolean isValidRow(char row) {
        return row == 'A' || row == 'B' || row == 'C' || row == 'D';
    }


     // Get maximum number of seats for a given row

    private static int getMaxSeatsForRow(char row) {
        switch (row) {
            case 'A':
            case 'D':
                return 14;
            case 'B':
            case 'C':
                return 12;
            default:
                return 0;
        }
    }


     // Check if seat number is valid for the given row

    private static boolean isValidSeat(char row, int seatNumber) {
        int maxSeats = getMaxSeatsForRow(row);
        return seatNumber >= 1 && seatNumber <= maxSeats;
    }


     // Check if a seat is taken (returns true if taken, false if available)

    private static boolean isSeatTaken(char row, int seatNumber) {
        int[] rowArray = getRowArray(row);
        if (rowArray != null) {
            return rowArray[seatNumber - 1] == 1; // Convert to 0-based index
        }
        return false;
    }


     // Set seat status (0 = available, 1 = taken)

    private static void setSeatStatus(char row, int seatNumber, int status) {
        int[] rowArray = getRowArray(row);
        if (rowArray != null) {
            rowArray[seatNumber - 1] = status; // Convert to 0-based index
        }
    }


     // Get the array reference for a given row

    private static int[] getRowArray(char row) {
        switch (row) {
            case 'A': return rowA;
            case 'B': return rowB;
            case 'C': return rowC;
            case 'D': return rowD;
            default: return null;
        }
    }

    /**
      Calculate seat price based on position
      Seats 1-5: £200, Seats 6-9: £150, Seats 10+: £180
     */
    private static double calculateSeatPrice(char row, int seatNumber) {
        if (seatNumber >= 1 && seatNumber <= 5) {
            return 200.0;
        } else if (seatNumber >= 6 && seatNumber <= 9) {
            return 150.0;
        } else {
            return 180.0;
        }
    }


     // Remove ticket from tickets array when seat is cancelled

    private static void removeTicketFromArray(char row, int seatNumber) {
        for (int i = 0; i < ticketCount; i++) {
            if (tickets[i] != null &&
                    tickets[i].getRow() == row &&
                    tickets[i].getSeat() == seatNumber) {

                // Shift remaining elements left
                for (int j = i; j < ticketCount - 1; j++) {
                    tickets[j] = tickets[j + 1];
                }
                tickets[ticketCount - 1] = null;
                ticketCount--;
                break;
            }
        }
    }
}
