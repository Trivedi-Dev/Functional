package streamappi.com;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ParallelDemo {

    public static void main(String[] args) {




        System.out.println("----------------------Find sum of numbers using parallelStream-------------------");
        int a[]={12,768,54,378};

        int sum1 = Arrays.stream(a).sum();
        System.out.println(sum1);

        int sum = Arrays.stream(a).parallel().sum();
        System.out.println(sum);

        System.out.println("----------------------Count how many even numbers using parallelStream------------------");
        int b[]={20,45,67,80,33,77};

        long count = Arrays.stream(b).parallel().filter(ac -> ac % 2 == 0).count();
        System.out.println(count);


        System.out.println("----------------------Convert list of strings to uppercase using parallelStream-------------------");
        String str="ridhikar";
        List<String> list = str.chars().parallel().mapToObj(c -> String.valueOf((char) c).toUpperCase()).toList();
        System.out.println(list);
        System.out.println("----------------------Find maximum number using parallelStream-------------------");
        int i = Arrays.stream(a).parallel().max().orElseThrow();
        System.out.println(i);

        List<Integer> collect = Arrays.stream(a).parallel().boxed().sorted(Comparator.reverseOrder()).limit(2).skip(1)
                .collect(Collectors.toList());
        System.out.println(collect);


        System.out.println("----------------------Remove duplicates using parallelStream-------------------");

                       str.chars().mapToObj(c->(char)c).distinct()
                         .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                               .entrySet().stream()
                               .filter(ma->ma.getValue()==1).forEach(x-> System.out.println(x.getKey()));



    }
}
