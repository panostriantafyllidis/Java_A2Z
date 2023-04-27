package gr.aueb.elearn.ch6;

import java.util.Scanner;

public class ArrayPopulate {
    public static void main(String[] args) {

        //Option 1
/*        int[] ages = new int[5];
        ages[0] =19;
        ages[1] =20;
        ages[2] =23;
        ages[3] =30;
        ages[4] =22;*/

        //Option 2
        //int[] ages = {19,20,23,22,30};

        //Option 3
        Scanner in = new Scanner(System.in);
        int[] ages= new int[5];

        for (int i=0 ; i<ages.length; i++){
            System.out.println("Provide the number for the position "+(i+1));
            ages[i]= in.nextInt();
        }



        for (int i =0; i< ages.length; i++){
            System.out.println(ages[i] + " ");
        }

    }
}
