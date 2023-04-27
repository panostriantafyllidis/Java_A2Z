package gr.aueb.elearn.ch6;

public class ArrayTwoDim {
    public static void main(String[] args) {
        int[][] array1= new int [5][];
        array1[0] = new int [2];
        array1[1] = new int [3];
        array1[2] = new int [1];
        array1[3] = new int [5];
        array1[4] = new int [7];

        for (int i =0 ; i < array1.length; i++){
            for (int j =0; j <array1[i].length; j++){
                System.out.print(array1[i][j]+ " ");
            }
            System.out.println();
        }

        System.out.println();

        for (int [] row : array1){
            for (int element : row ){
                System.out.print(element + " ");
            }
            System.out.println();
        }
    }
}
