package gr.aueb.elearn.ch13.ArrayListTraverse;

import gr.aueb.elearn.ch13.ArrayListTraverse.Contact;

import java.util.ArrayList;
import java.util.List;

public class Traverse {

    public static void main(String[] args) {
        List<Contact> contacts = new ArrayList<>();

        contacts.add(new Contact("Alice"));
        contacts.add(new Contact("Barbara"));
        contacts.add(new Contact("Cassidy"));
        contacts.add(new Contact("Daniel"));

       /* for (Contact contact : contacts) {
            System.out.println(contact);
        }
        */
        contacts.forEach(System.out::println);

/*
        Iterator<Contact> it = contacts.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        Iterator<Contact> it2 = contacts.iterator();
        while(it2.hasNext()){
            Contact contact= it2.next();
            if (contact.getName().equals("Alice")){
                it2.remove();
            }
        }

        Iterator<Contact> it3 = contacts.iterator();
        while(it3.hasNext()){
            System.out.println(it3.next());
        }*/
    }
}
