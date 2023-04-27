package gr.aueb.elearn.ch6;

public class ArraySearchAndReplace {
    public static void main(String[] args) {
        boolean found = false;
        int[] marks = {5,3,1,8,9,10};

        for (int i=0;i<marks.length; i++){
            if (marks[i]==9){
                found=true;
                marks[i]=10;
            }
        }
        System.out.printf("The replacement was a %s", (found)? "success" : "failure");
    }
}
