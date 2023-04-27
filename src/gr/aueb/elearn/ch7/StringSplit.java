package gr.aueb.elearn.ch7;

import javax.sound.midi.Soundbank;

public class StringSplit {
    public static void main(String[] args) {
         String s="String Split Demo";

         String[] tokens=s.split(" ");

         for (String token : tokens ){
             System.out.println(token);
         }
    }
}
