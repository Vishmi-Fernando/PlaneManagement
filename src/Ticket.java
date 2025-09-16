import java.io.FileWriter;
import java.io.IOException;

/*
  Ticket class to store ticket information including passenger details
 */
public class Ticket {
    // Private attributes
    private char row;
    private int seat;
    private double price;
    private Person person; // Person object from Task 7

    /*
      Constructor to create a Ticket object
     */
    public Ticket(char row, int seat, double price, Person person) {
        this.row = row;
        this.seat = seat;
        this.price = price;
        this.person = person;
    }

    // Getter methods

    /*
      Get the seat row
      @return The seat row character
     */
    public char getRow() {
        return row;
    }

    /*
      Get the seat number
      @return The seat number
     */
    public int getSeat() {
        return seat;
    }

    /*
      Get the ticket price
      @return The ticket price
     */
    public double getPrice() {
        return price;
    }

    /*
      Get the Person object
      @return The Person object containing passenger information
     */
    public Person getPerson() {
        return person;
    }

    // Setter methods

    /*
      Set the seat row
      @param row The seat row to set
     */
    public void setRow(char row) {
        this.row = row;
    }

    /*
      Set the seat number
      @param seat The seat number to set
     */
    public void setSeat(int seat) {
        this.seat = seat;
    }

    /*
      Set the ticket price
      @param price The price to set
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /*
      Set the Person object
      @param person The Person object to set
     */
    public void setPerson(Person person) {
        this.person = person;
    }

    /*
      Print complete ticket information including passenger details
     */
    public void printTicketInfo() {
        System.out.println("Ticket Information:");
        System.out.println("Seat: " + row + seat);
        System.out.println("Price: £" + price);
        System.out.println();
        // Print person information using the Person class method
        person.printPersonInfo();
    }

    /*
      Save ticket information to a file
      The file name format is: [ROW][SEAT].txt
     */
    public void save() {
        String filename = row + String.valueOf(seat) + ".txt";

        try {
            FileWriter writer = new FileWriter(filename);

            // Write ticket information to file
            writer.write("PLANE TICKET INFORMATION\n");
            writer.write("========================\n\n");

            writer.write("Seat: " + row + seat + "\n");
            writer.write("Price: £" + price + "\n\n");

            writer.write("PASSENGER INFORMATION\n");
            writer.write("===================\n");
            writer.write("Name: " + person.getName() + "\n");
            writer.write("Surname: " + person.getSurname() + "\n");
            writer.write("Email: " + person.getEmail() + "\n");

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving ticket to file: " + e.getMessage());
        }
    }
}
