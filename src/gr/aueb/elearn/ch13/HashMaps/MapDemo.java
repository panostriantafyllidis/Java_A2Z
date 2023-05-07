package gr.aueb.elearn.ch13.HashMaps;

import java.util.*;

public class MapDemo {
    public static void main(String[] args) {

        //HashMap - Ranks randomly
        //Map<String, String> countries = new HashMap<>();

        //TreeMap - Ranks in order
        Map<String, String> countries = new TreeMap<>();

        countries.put("GR", "Greece");
        countries.put("FR", "France");
        countries.put("USA", "United States of America");
        countries.put("IT", "Italy");
        countries.put("GER", "Germany");

        countries.forEach((k,v)-> System.out.println(k + "\t" + v));

/*        Iterator<Map.Entry<String, String>> it = countries.entrySet().iterator();
        while (it.hasNext()){
            Map.Entry<String ,String> entry = it.next();
            System.out.println(entry.getKey()+"\t"+entry.getValue());
        }

        for (Map.Entry<String,String> entry : countries.entrySet()){
            System.out.println(entry.getKey()+"\t"+entry.getValue());
        }

        countries.forEach((k,v)-> System.out.println(k + "\t" + v));

        Iterator<Map.Entry<String, String>> it2 = countries.entrySet().iterator();
        while (it2.hasNext()){
            Map.Entry<String ,String> entry = it2.next();
            if(entry.getKey().equals("FR")) {
                it2.remove();
            }
        }
        countries.forEach((k,v)-> System.out.println(k + "\t" + v));


        Iterator<Map.Entry<String, String>> it3 = countries.entrySet().iterator();
        List<String> toBeRemoved = new ArrayList<>();
        while (it3.hasNext()){
            Map.Entry<String ,String> entry = it3.next();
            if(entry.getKey().matches("[A-Z]{2}")) {
                toBeRemoved.add(entry.getKey());
            }
        }

        toBeRemoved.forEach(countries::remove);
        countries.forEach((k,v)-> System.out.println(k + "\t" + v));
*/
    }
}
