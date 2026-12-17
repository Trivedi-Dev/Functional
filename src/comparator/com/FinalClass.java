package comparator.com;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class FinalClass {

    public static void main(String[] args) {

        List<CustomClass>  list=new ArrayList<>();
        list.add(new CustomClass("Ganesh",10));
        list.add(new CustomClass("Ganu",20));
        list.add(new CustomClass("Ram",30));
        list.add(new CustomClass("Siya",40));
        System.out.println("-------Comparator based on name-------");
       Collections.sort(list,new NameComparator());
       System.out.println(list);

        System.out.println("-------Comparator based on ID-------");
       Collections.sort(list,new IDCompartor());
        System.out.println(list);

        System.out.println("-------Comparable-------");
       Collections.sort(list);
        System.out.println(list);



    }

}

