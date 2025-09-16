public class Person {
    // Private attributes
    private String name;
    private String surname;
    private String email;


     // Constructor to create a Person object with name, surname, and email

    public Person(String name, String surname, String email) {
        this.name = name;
        this.surname = surname;
        this.email = email;
    }

    // Getter methods

    /*
      Get the person's first name
      @return The first name
     */
    public String getName() {
        return name;
    }

    /*
      Get the person's surname
      @return The surname
     */
    public String getSurname() {
        return surname;
    }

    /*
      Get the person's email address
      @return The email address
     */
    public String getEmail() {
        return email;
    }

    // Setter methods

    /*
      Set the person's first name
      @param name The first name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /*
      Set the person's surname
      @param surname The surname to set
     */
    public void setSurname(String surname) {
        this.surname = surname;
    }

    /*
      Set the person's email address
      @param email The email address to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /*
      Print the person's information in a formatted way
     */
    public void printPersonInfo() {
        System.out.println("Passenger Information:");
        System.out.println("Name: " + name);
        System.out.println("Surname: " + surname);
        System.out.println("Email: " + email);
    }
}