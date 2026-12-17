package streamFunctional;

import java.sql.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class MixArray {

    public static void main(String[] args) {

       int a[]={23,456,789,564,235};

        List<String> aa=Arrays.asList("Java",".Net","Azure","Pyspark") ;

        System.out.println("-- find first array ---");

        Optional<Integer> first = Arrays.stream(a).boxed().sorted(Comparator.reverseOrder()).findFirst();
        System.out.println(first.get());
        System.out.println("-- find second array---");

        Stream<Integer> skip = Arrays.stream(a).boxed().sorted(Comparator.reverseOrder()).limit(2).skip(1);
        skip.forEach(System.out::println);
        System.out.println("-- find any array---");

        Optional<Integer> any = Arrays.stream(a).boxed().sorted(Comparator.reverseOrder()).findAny();
        System.out.println(any.get());

        // reduce example

        System.out.println("--------Counting value--------");
        Integer reduce = Arrays.stream(a).boxed().reduce(1, (c, b) -> (c + b));
        System.out.println(reduce);

        System.out.println("--------Counting String--------");
        String reduce1 = aa.stream().reduce("", (e, f) ->   e +" "+ f);
        System.out.println(reduce1);

        // count

        System.out.println("--------Counting value--------");
        System.out.println("--------Counting String--------");

        // Anymatch

        System.out.println("-------Any match in array--------");
        System.out.println("-------Any match in String--------");

// All Match
        System.out.println("-------All match in array--------");
        System.out.println("-------All match in String--------");

        // Non Match

        System.out.println("-------Non match in array--------");
        System.out.println("-------Non match in String--------");

// Min
        System.out.println("---------Min in array-----------");
        System.out.println("---------Min in String-----------");
// Max
        System.out.println("---------Max in array-----------");
        System.out.println("---------Max in String-----------");
    }
}
