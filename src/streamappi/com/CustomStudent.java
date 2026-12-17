package streamappi.com;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CustomStudent {

    // record is immutable  also it get store in heap memory  , It is java 7 feature...
record Student( String studentName,int studentAge ,double studentFees
        ,String studentDepartment,int studentID,long studentPhonenum){}

    public static void main(String[] args) {

        List<Student> stu= Arrays.asList(
      new Student("Ganesh",16,23415.6,"B.Tech",1,92345678),
      new Student("Ram",17,63415.6,"M.Tech",2,82345778),
      new Student("Siya",18,83415.8,"B.Tech",3,97345778),
      new Student("Krishna",19,41955.9,"MBA",4,77365778),
      new Student("Radha",20,97955.9,"M.Tech",5,67355778),
      new Student("Radha",20,97955.9,"M.Tech",5,67355778),
      new Student("Shiv",21,92865.5,"MBA",6,77355778),
      new Student("Parvati",22,78865.6,"BBA",7,89355778)
        );

        System.out.println("------------print all data-------------");

        for(Student stud:stu){
            System.out.println(stud);
        }
        System.out.println("------------print all data using forEach loop-------------");
        stu.forEach(System.out::println);

        System.out.println("------------print all data  removing duplicates-------------");
        Set<Student> set=new HashSet<>(stu);
        for(Student nn:set){
            System.out.println(nn);
        }
        List<Student> list = stu.stream().distinct().toList();
        System.out.println(list);
        System.out.println(list.size());

        System.out.println("------------Find max fees-------------");
        Optional<Student> max = stu.stream().max(Comparator.comparingDouble(Student::studentFees));
        System.out.println(max.get());

        System.out.println("------------Find min fees-------------");

        Optional<Student> min = stu.stream().min(Comparator.comparingDouble(Student::studentFees));
        System.out.println(min.get());

        System.out.println("-------------Find student fees as per condition------------");

        List<Student> list1 = stu.stream().filter(St -> St.studentFees > 80000).toList();
        list1.forEach(System.out::println);
//        System.out.println(list1);

        System.out.println("-------------Find student average fees -------------");
        Double collect = stu.stream().collect(Collectors.averagingDouble(Student::studentFees));
        System.out.println(collect);

        System.out.println("-------------Find student   average fees -------------");
        List<Student> list2 = stu.stream().filter(avg -> avg.studentFees > collect).toList();
       list2.forEach(System.out::println);

        System.out.println("-------------Find student   average fees in each department-------------");
        Map<String, Double> collect1 = stu.stream().collect(Collectors.groupingBy(Student::studentDepartment, Collectors.averagingDouble(Student::studentFees)));
//        System.out.println(collect1);
collect1.forEach((k,y)-> System.out.println(k+" "+y));

        System.out.println("-------------Find student   max fees  in each department -------------");

        Map<String, Optional<Student>> collect2 = stu.stream().collect(Collectors.groupingBy(Student::studentDepartment, Collectors.maxBy(Comparator.comparingDouble(Student::studentFees))));
collect2.forEach((ke,vu)-> System.out.println(ke+" "+vu));


        System.out.println("-------------sort student  fees -------------------");

        List<Student> list3 = stu.stream().sorted(Comparator.comparingDouble(Student::studentFees)).toList();
        list3.forEach(System.out::println);

        System.out.println("-------------sort student  fees  then age -------------------");
        List<Student> list4 = stu.stream().sorted(Comparator.comparingDouble(Student::studentFees)
                .thenComparingInt(Student::studentAge)).toList();
list4.forEach(System.out::println);
    }
}
