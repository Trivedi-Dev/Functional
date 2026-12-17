package AxamDEMO;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Coding {

    public static void main(String[] args) {

        int a[]={1,2,3,2,4,5,1,6};

        Set<Integer> dp= new HashSet<>();
        for(int num:a){
           dp.add(num);
        }


        System.out.println( dp);
    }
}



