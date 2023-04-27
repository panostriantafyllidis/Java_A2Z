package gr.aueb.elearn.ch7;

import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;

/**
 * Creates strings with StingBuilder
 */
public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        String result="";
        long timeStart,timeEnd;
        double StringConcatTime, StringBuilderConcatTime;

        timeStart=System.currentTimeMillis();
        for (int i = 1; i<=50_000; i++){
            result=result+i;

        }
        timeEnd= System.currentTimeMillis();
        StringConcatTime = (double) (timeEnd-timeStart)/1000;

        timeStart=System.nanoTime();
        for(int i=1;i<=50_000;i++){
            sb.append(i);
        }
        timeEnd=System.nanoTime();
        StringBuilderConcatTime=(double) (timeEnd-timeStart)/1_000_000;

        System.out.println("Concatenation: String vs String Builder time in sec");
        System.out.println(StringBuilderConcatTime+" sec vs "+StringConcatTime+" sec");
    }
}
