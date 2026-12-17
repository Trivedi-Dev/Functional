package collection.com;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class FinalArraylist {

    public static void main(String[] args) {

        List<CustomArraylist> arry= Arrays.asList(
                new CustomArraylist("Azure","B.Tech",19,1),
                new CustomArraylist("Java","M.Tech",18,2),
                new CustomArraylist("Dhruv","B.Tech",27,3),
                new CustomArraylist("DotNet","BBA",20,4),
                new CustomArraylist("PySpark","MBA",21,5)
        );

        Collections.sort(arry, Comparator.comparing(CustomArraylist::getStudentAge));
        arry.forEach(System.out::println);
        System.out.println("------------Decending order-------------");
        Collections.sort(arry,Comparator.comparing(CustomArraylist::getStudentName).reversed());
        arry.forEach(System.out::println);

        List<Integer> num=Arrays.asList(10,20,30,55,44,67,89);
        Integer max = Collections.max(num);
        System.out.println(max);

        Integer min = Collections.min(num);
        System.out.println(min);

        Collections.reverse(num);
        System.out.println(num);

    }
}
