package gr.aueb.elearn.ch11.GenericEntity;

public class GenericEntity {
    public long id;
    private String firstName;
    private String lastName;

    public GenericEntity(){

    }

    public GenericEntity(long id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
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

    @Override
    public String toString() {
        return id + "/t" + firstName + "/t" + lastName + "/t";
    }
}
