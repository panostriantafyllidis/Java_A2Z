package gr.aueb.elearn.ch11;

import gr.aueb.elearn.ch11.GenericEntity;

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
    public String toString() {
        return super.toString() + yearOfStudies;
    }

    public void A(){
        System.out.println("A");
    }
}
