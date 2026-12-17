package treedemo;

import java.util.*;

public class SetDemo {

    public static void main(String[] args) {

        Set<String> hashSet = new HashSet<>();
        Set<String> linkedHashSet = new LinkedHashSet<>();
        Set<String> treeSet = new TreeSet<>();

        hashSet.add("Banana");
        hashSet.add("Apple");
        hashSet.add("Mango");
        hashSet.add(null);

        linkedHashSet.add("Banana");
        linkedHashSet.add("Apple");
        linkedHashSet.add("Mango");
        linkedHashSet.add(null);

        treeSet.add("Banana");
        treeSet.add("Apple");
        treeSet.add("Mango");
//        treeSet.add(null);


        System.out.println("HashSet: " + hashSet);
       // anything could be
        System.out.println("LinkedHashSet: " + linkedHashSet);
        // banana
        // Apple
        // Mango
        // Null
        System.out.println("TreeSet: " + treeSet);
        // apple
        // Banana
        // Mango
        // it will not accept null



    }
}
