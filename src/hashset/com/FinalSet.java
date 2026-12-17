package hashset.com;

import java.util.HashSet;

public class FinalSet {
    public static void main(String[] args) {

        HashSet<CustomSet> hsh=new HashSet<>();
        CustomSet s1=new CustomSet("Ganesh",10);
        CustomSet s2=new CustomSet("Ram",20);
        CustomSet s3=new CustomSet("Siya",30);
        CustomSet s4=new CustomSet("Ganu",40);
        CustomSet s5=new CustomSet("Null",50);
        CustomSet s6=new CustomSet("Siya",30);
        CustomSet s7=new CustomSet("Siya",80);

        hsh.add(s1);
        hsh.add(s2);
        hsh.add(s3);
        hsh.add(s4);
        hsh.add(s5);
        hsh.add(s6);
        hsh.add(s7);
        s2.setUserId(80);


        System.out.println(hsh.size());




    }
}
