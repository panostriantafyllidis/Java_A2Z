package gr.aueb.elearn.ch12;

public class Student extends GenericEntity {
private String yearOfStudies;
    public Student(){

    }

    public Student(long id, String firstName, String lastName, String yearOfStudies) {
        super(id, firstName, lastName);
        this.yearOfStudies = yearOfStudies;
    }

    public String getYearOfStudies() {
        return yearOfStudies;
    }

    public void setYearOfStudies(String yearOfStudies) {
        this.yearOfStudies = yearOfStudies;
    }

    @Override
    public void print() {
        super.print();
        System.out.print(yearOfStudies);
    }
}
