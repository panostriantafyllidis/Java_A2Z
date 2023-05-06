package gr.aueb.elearn.ch13.StackAndQueues;

import java.util.ArrayDeque;
import java.util.Deque;


public class QueueDEMO {
    public static void main(String[] args) {
        Deque<Contact> stack = new ArrayDeque<>();
        int head=1;

        //stack.addLast
        do{
            stack.addLast(new Contact(String.format("%s", head++)));
        }while(head !=10);

        head = 1;

        //stack.poll
        do{
            Contact contact =stack.poll();
            System.out.println(contact);
            head++;
        }while(head !=10);

    }
}
