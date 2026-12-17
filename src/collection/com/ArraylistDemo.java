package collection.com;

import java.util.*;

public class ArraylistDemo {

    public static void main(String[] args) {


        List fruit=new ArrayList();
        fruit.add("Orange");
        fruit.add("Mango");
        fruit.add("Orange");
        fruit.add("Apple");
        fruit.add("watermelon");
        fruit.add(10);



        for (int i=0; i<fruit.size();i++)
        {
            if (fruit.get(i).equals("Apple")){
                System.out.println(fruit.get(i));
            }


        }


        List<Integer> a1= new ArrayList<>();
        a1.add(1);
        a1.add(2);
        a1.add(null);
        a1.add(null);
        System.out.println(a1); // 1
        System.out.println(a1.get(2));
        System.out.println(a1.size());
        for(int i=0;i<a1.size();i++){

          System.out.println(a1.get(i));
        }

        // if we have thousands data n we wants null then we will use


        List  a2=a1;  // Raw type assignment( When we use raw type(List a2) we lose type safety ->can insert any object
        System.out.println(a2);// 1
        a2.add("String");  // so we can add the element
        List<String>a3=a2; //
        System.out.println(a3); //string
        // a3.add(3);
        a1.remove(1);
        System.out.println(a1);

        System.out.println(fruit);


       // int ar[]={1,6,9,4,5,6,7};
//        for(int i=0;i<ar.length;i++){
//            System.out.println(ar[i]);
//        }



        // unmodify the  array so that we can not add any new thing /


    }



}
