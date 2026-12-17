package map.com;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MapFinal {

    public static void main(String[] args) {

        Map<MapCustom,Integer> hash=new LinkedHashMap<>();
        hash.put(new MapCustom("Azure",2387.9,10),1);
        hash.put(new MapCustom("Java Devloper",6587.7,20),2);
        hash.put(new MapCustom("DOt Net",7387.3,30),3);
        hash.put(new MapCustom("Pyspark",98965.2,40),4);
        hash.put(new MapCustom("Azure",2387.9,10),1);
        hash.put(new MapCustom("Big Data",85487.9,50),5);


        for(Map.Entry<MapCustom,Integer>entry: hash.entrySet()){

            System.out.println(entry.getKey()+" , "+entry.getValue());

        }
        System.out.println("--------forEach loop--------");
        hash.entrySet().forEach(System.out::println);

        System.out.println("--------Remove duplicate--------");

        Map<MapCustom, Integer> collect = hash.entrySet().stream().distinct().collect
                (Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
                 collect.entrySet().forEach(System.out::println);


        System.out.println("-------- Find highest salary--------");

        Optional<MapCustom> max = hash.keySet().stream().max(Comparator.comparingDouble(MapCustom::getUserSalary));
        System.out.println(max.get());

        System.out.println("-------- Find  Second highest salary--------");

        List<MapCustom> list = hash.keySet().stream().sorted(Comparator.comparingDouble(MapCustom::getUserSalary).reversed())
                .limit(2).skip(1).toList();
        System.out.println(list);

        System.out.println("-------- Find  avg salary--------");
        Double collect1 = hash.keySet().stream().collect(Collectors.averagingDouble(MapCustom::getUserSalary));
        System.out.println(collect1);

        System.out.println("-------- sort salary then age--------");
        List<MapCustom> list1 = hash.keySet().stream().sorted(Comparator.comparingDouble(MapCustom::getUserSalary)
                .thenComparingInt(MapCustom::getUserAge)).toList();
        list1.forEach(System.out::println);
    }

}
