package gr.aueb.elearn.ch12.arraylist;

import java.util.TreeMap;

public class TraineeCityDemo {
    public static void main(String[] args) {
        City athens = new City();
        athens.setDescription("Athens");

        Trainee alice = new Trainee();
        alice.setName("Alice");
        alice.setCity(athens);

        if (athens.insert(alice)) {
            System.out.println(alice.getName() + " was added in " + alice.getCity());
        }
    }
}
