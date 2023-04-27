package gr.aueb.elearn.ch6;

public class ArrayMinMax {
    public static void main(String[] args) {
        int[] marks={5,3,17,8,10};
        int minValue= Integer.MAX_VALUE;
        int minPosition = -1;
        int maxValue= Integer.MIN_VALUE;
        int maxPosition = -1;

        for (int i = 0 ; i < marks.length; i++){
            if (marks[i]<minValue){
                minValue=marks[i];
                minPosition = i;
            }
        }
        for (int i = 0 ; i < marks.length; i++) {
            if (marks[i] > maxValue) {
                maxValue = marks[i];
                maxPosition = i;
            }
        }
        System.out.printf("MinValue = %d & Min Position = %d\n",minValue,minPosition);
        System.out.printf("MaxValue = %d & Max Position = %d",maxValue,maxPosition);
    }
}
