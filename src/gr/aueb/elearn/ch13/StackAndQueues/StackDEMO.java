package gr.aueb.elearn.ch13.StackAndQueues;

import java.util.Deque;
import java.util.LinkedList;

public class StackDEMO {
    public static void main(String[] args) {
        Deque<Contact> stack = new LinkedList<>();
        int head=1;

        //stack.push
        do{
            stack.push(new Contact(String.format("%s", head++)));
        }while(head !=10);

        head = 1;

        //stack.pop
        do{
            Contact contact =stack.pop();
            System.out.println(contact);
            head++;
        }while(head !=10);

    }
}
