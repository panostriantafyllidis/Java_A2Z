package gr.aueb.elearn.ch11;

/**
 * POJO (Plain Old Java Object) for class 'Student'
 */
public class StudentPOJO {
    //Fields
    private int id;
    private String firstName;
    private String lastName;

//  ====>> !!! <<=====
    /*
    To make the below process faster, we write the "public Student() {}

    Then we  right-click -> Generate -> 1. Constructors -> 2. Setters & Getters
    -> And we are done, IntelliJ does it automatically using the Fields.
     */

    //Methods AKA Constructors & Setters/Getters
    public StudentPOJO() {
    }

    public StudentPOJO(int id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
