package gr.aueb.elearn.ch11.GenericEntity;

public class GenericEntityDriver {
    public static void main(String[] args) {

        //11.7-InstanceOf
        GenericEntity[] genericEntities={
                new Student(1,"Maria","Mourelatou","Y2"),
                new Student(2,"Bob","Daniels","Y4"),
                new Student(3,"George","Michels","Y1"),
                new Teacher(1,"John","Owens","History Lecturer")
        };

        for (GenericEntity genericEntity : genericEntities){
            if (genericEntity instanceof  Student) {
                printEntity(genericEntity);
                System.out.println();
            }
        }



/*
        //11.5-GenericEntity
        GenericEntity maria = new Student(1, "Maria", "Adamopoulou", "Y3");
        GenericEntity mathTeacher = new Teacher(1, "John", "Papadopoulos", "Maths Lecturer");

        maria.print();
        System.out.println();
        mathTeacher.print();


        //11.6-Polymorphism (++ Making Student/Teacher into GenericEntity above)
       ((Student) maria).A();

        printEntity(maria);

        System.out.println();

        printEntity(mathTeacher);
*/
    }

    public static void printEntity(GenericEntity genericEntity) {
        System.out.println(genericEntity.toString());
    }
}
