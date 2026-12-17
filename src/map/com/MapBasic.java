package map.com;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class MapBasic {

    public static void main(String[] args) {


        Map<String ,Integer>hash=new HashMap<>();
        hash.put("Azure",50);
        hash.put("Spark",20);
        hash.put("Java",30);
        hash.put("Python",40);
        hash.put("Azure",50);
        hash.put("Null",50);
        hash.put("Null",60);
        hash.put("Dhruv",15);
        hash.put("Ridhika",25);

        System.out.println("---------Based on condition-----------");
        for(Map.Entry<String,Integer>entry:hash.entrySet()){
            if(entry.getValue()>30){
                System.out.println(entry.getKey()+","+entry.getValue());
            }
        }

      System.out.println("------sort based on value--------------");

        Map<String, Integer> collect = hash.entrySet().stream().sorted(Map.Entry.comparingByValue())

                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,(e1,e2)->e1, LinkedHashMap::new));
        System.out.println(collect);

        System.out.println("------sort based on key--------------");

        Map<String, Integer> collect1 = hash.entrySet().stream().sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,  (n1,n2)->n1, LinkedHashMap::new));
        System.out.println(collect1);

    }




}
