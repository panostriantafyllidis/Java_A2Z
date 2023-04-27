package gr.aueb.elearn.ch12;

import javax.sound.midi.Soundbank;

public class GenericEntityDriver {
    public static void main(String[] args) {

        Student maria = new Student(1, "Maria", "Adamopoulou", "Y3");
        Teacher mathTeacher = new Teacher(1, "John", "Papadopoulos", "Maths Lecturer");

        maria.print();
        System.out.println();
        mathTeacher.print();
    }
}
