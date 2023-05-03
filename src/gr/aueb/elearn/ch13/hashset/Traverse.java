package gr.aueb.elearn.ch13.hashset;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Traverse {
    public static void main(String[] args) {
        Set<Contact> contacts = new TreeSet<>();

        contacts.add(new Contact("Alice"));
        contacts.add(new Contact("Cassidy"));
        contacts.add(new Contact("Barbara"));
        contacts.add(new Contact("Daniel"));

        contacts.forEach(System.out::println);
    }
}
