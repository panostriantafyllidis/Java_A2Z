package gr.aueb.elearn.ch12;

public class Teacher extends GenericEntity {
    private String title;

    public Teacher(){

    }

    public Teacher(long id, String firstName, String lastName, String title) {
        super(id, firstName, lastName);
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public void print() {
        super.print();
        System.out.print(title);
    }
}
