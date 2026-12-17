package collection.com;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class XYZ {

    public static void main(String[] args) {

        int n[]={1,1,2,2,2,2,3,4};

       Map<Integer, Long> map = Arrays.stream(n).boxed()
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        List<Integer> collect = map.entrySet().stream().filter(x -> x.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
        System.out.println(collect);



        //int a[]={1,2,3,5,6};
        //
        //       int n=a.length+1;
        //       int expectSum=n*(n+1)/2;
        //       int actulSum= Arrays.stream(a).sum();
        //       int missingSum=expectSum-actulSum;
        //        System.out.println(missingSum);
    }
}
