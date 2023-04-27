package gr.aueb.elearn.ch11;


public class StudentDriver {

    public static void main(String[] args) {
        //Default Constructor
        Student alice = new Student();
        //Overloaded Constructor
        Student bob = new Student(2, "Bob","Burgers");


        alice.setId(1);
        alice.setFirstName("Alice");
        alice.setLastName("Wonderland");

        System.out.println("Print Alice");
        System.out.println("id = " + alice.getId());
        System.out.println("First Name = " + alice.getFirstName());
        System.out.println("Last Name = " + alice.getLastName());

        System.out.println("Print Bob");
        System.out.println("id = " + bob.getId());
        System.out.println("First Name = " + bob.getFirstName());
        System.out.println("Last Name = " + bob.getLastName());



    }


}


