package treedemo;

import hashset.com.CustomSet;

import java.util.*;

public class FinalTreeSet  {
    public static void main(String[] args) {

     Set<CustomTreeSet> set=new TreeSet<>();


       set.add(new CustomTreeSet("Ganesh",10));
        set.add(  new CustomTreeSet("Ram",20));
        set.add( new CustomTreeSet("Siya",30));
        set.add(new CustomTreeSet("Siya",30));




        System.out.println(set);

    }



}
