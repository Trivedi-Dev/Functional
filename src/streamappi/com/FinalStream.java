package streamappi.com;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FinalStream {

    public static void main(String[] args) {

        List<CustomStream> list= Arrays.asList(
                new CustomStream("Ganesh","Male",1,17,"BCA",2234.5),
                new CustomStream("Radha","Female",2,20,"MCA",7334.9),
                new CustomStream("Ganesh","Male",6,17,"BCA",2234.5),
                new CustomStream("Ram","Male",3,19,"B.Tech",554.6),
                new CustomStream("Siya","Female",4,18,"M.Tech",9834.5),
                new CustomStream("Ridhika","Female",5,25,"BBA",234.5),
                new CustomStream("Krishna","Male",8,16,"BBA",8934.5)
        );

        System.out.println("------------print all data-------------");

        for(CustomStream st:list){
            System.out.println(st);
        }
        System.out.println("------------print all data using forEach loop-------------");

        list.forEach(System.out::println);

        System.out.println("------------Find max fees-------------");

        Optional<CustomStream> max = list.stream().max(Comparator.comparingDouble(CustomStream::getSalary));
        System.out.println(max.get());

        System.out.println("------------Find min fees-------------");

        Optional<CustomStream> min = list.stream().min(Comparator.comparingDouble(CustomStream::getSalary));
        System.out.println(min.get());

        System.out.println("-------------Find student fees as per condition------------");
        List<CustomStream> list1 = list.stream().filter(sal -> sal.getSalary() > 4000).toList();
      list1.forEach(System.out::println);

        System.out.println("-------------Find student average fees -------------");

        Double collect = list.stream().collect(Collectors.averagingDouble(CustomStream::getSalary));
        System.out.println(collect);

        System.out.println("-------------Find student   average fees in each department-------------");
        Map<String, Double> collect1 = list.stream().collect(Collectors.groupingBy(CustomStream::getDepartment,
                Collectors.averagingDouble(CustomStream::getSalary)));
        System.out.println(collect1);

        System.out.println("-------------Find student   max fees  in each department -------------");

        Map<String, Optional<CustomStream>> collect2 = list.stream().collect(Collectors.groupingBy(CustomStream::getDepartment,
                Collectors.maxBy(Comparator.comparingDouble(CustomStream::getSalary))));
        System.out.println(collect2);

        System.out.println("-------------sort student  fees -------------------");
        List<CustomStream> list2 = list.stream().sorted(Comparator.comparingDouble(CustomStream::getSalary)).toList();
        System.out.println(list2);

        System.out.println("-------------sort student  fees  then age -------------------");

List<CustomStream>list3=list.stream().sorted(Comparator.comparingDouble(CustomStream::getSalary).thenComparingInt(CustomStream::getAge))
                .toList();
        System.out.println(list3);

        System.out.println("----------------------- find top two highest salary  --------------------");
        Stream<CustomStream> skip = list.stream().sorted(Comparator.comparingDouble(CustomStream::getSalary).reversed()).limit(2).skip(1);
       skip.forEach(System.out::println);

        System.out.println("----------------------- find lowest second salary  --------------------");
        Stream<CustomStream> skip1 = list.stream().sorted(Comparator.comparingDouble(CustomStream::getSalary)).limit(2).skip(1);
        skip1.forEach(System.out::println);
        System.out.println("----------------------- print the details ,whome age > then 18 --------------------");

        List<CustomStream> list4 = list.stream().filter(ag -> ag.getAge() > 18).toList();
        System.out.println(list4);
        System.out.println("----------------------- Saparate the high or low  salary based on avg salary --------------------");

        Map<Boolean, List<CustomStream>> collect3 = list.stream().collect(Collectors.partitioningBy(avg -> avg.getSalary() > collect));
        System.out.println(collect3);

        System.out.println("----------------------based on avg Age  --------------------");

        Double collect4 = list.stream().collect(Collectors.averagingInt(CustomStream::getAge));
        System.out.println(collect4);

        System.out.println("----------------------- Saparate  details based on condition --------------------");
        Map<Boolean, List<CustomStream>> collect5 = list.stream().collect(Collectors.partitioningBy(g -> g.getAge() > 20));
        System.out.println(collect5);


        System.out.println("----------------------grouping  department by there name --------------------");
        Map<String, Long> collect6 = list.stream().collect(Collectors.groupingBy(CustomStream::getDepartment, Collectors.counting()));
        System.out.println(collect6);
        System.out.println("----------------------grouping  by there age --------------------");

        Map<Integer, Long> col = list.stream().collect(Collectors.groupingBy(CustomStream::getAge, Collectors.counting()));
        System.out.println(col);
        System.out.println("----------------------Find by number index Details--------------------");

//        System.out.println("----------------------Find by Name  Female  Details--------------------");
//
//        List<CustomEmployee> female = Employee.stream().filter(na -> na.getUserGender().equals("Female")).toList();
//
//        female.forEach(System.out::println);
//
//        System.out.println("----------------------how many male & Female --------------------");
//        Map<String, Long> collect6 = Employee.stream().collect(Collectors.groupingBy(CustomEmployee::getUserGender, Collectors.counting()));
//
//        collect6.forEach((h,j)-> System.out.println(h+""+j));

        System.out.println("----------------------Find by any index Female  Details--------------------");
        System.out.println("----------------------Find by Name  Female  Details--------------------");
        System.out.println("----------------------how many male & Female --------------------");
        System.out.println("----------------------Get ID users--------------------");
        System.out.println("----------------------ID users--------------------");

//        System.out.println("----------------------Get Name users--------------------");
//
//        List<CustomEmployee> list = Employee.stream().filter(x -> x.getUserName() == "Siya").toList();
//        System.out.println(list);
//
//        System.out.println("----------------------how many male & Female --------------------");
//
//        Map<String, Long> Gen = Employee.stream().collect(Collectors.groupingBy(CustomEmployee::getUserGender, Collectors.counting()));
//        System.out.println(Gen);
//
//        System.out.println("----------------------Find all  Female  Details--------------------");
//
//        Employee.stream().filter(fe->fe.getUserGender().equals("Female")).forEach(System.out::println);

        //System.out.println("-------------. Sum of fees department-wise -------------");
        //
        //        Map<String, DoubleSummaryStatistics> collect4 = list.stream().collect(Collectors.groupingBy(CustomEmployee::getDepartment,
        //                Collectors.summarizingDouble(CustomEmployee::getSalary)));
        //
        //        System.out.println(collect4);
        //
        //
        //        System.out.println("-------------. Average fees department-wise -------------");
        //
        //        Map<String, Double> collect5 = list.stream().collect(Collectors.groupingBy(CustomEmployee::getDepartment,
        //                Collectors.averagingDouble(CustomEmployee::getSalary)));
        //
        //        System.out.println(collect5);
        //
        //        System.out.println("-------------. List all student names department-wise -------------");
        //        Map<String, List<String>> collect6 = list.stream().collect(Collectors.groupingBy(CustomEmployee::getDepartment
        //                , Collectors.mapping(CustomEmployee::getName, Collectors.toList())));
        //        System.out.println(collect6);

        // System.out.println("-------------. Find department having maximum students-------------");
        //
        //       list.stream().collect(Collectors.groupingBy(CustomEmployee::getDepartment,
        //                Collectors.counting())).entrySet().stream().filter(x->x.getValue()>1).forEach(System.out::println);

    }
}
