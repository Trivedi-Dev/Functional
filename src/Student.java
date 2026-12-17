import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;



public final class Student {


    private final String name;
    private final int age;
    private final List<String>  subjects;

    public Student(String name, int age, List<String> subjects) {

        this.name = name;
        this.age = age;
        this.subjects = subjects;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public List<String> getSubjects() {
        return subjects;
    }

    public static void main(String[] args) {

        List<Student> list = new ArrayList<>();

        list.add(new Student("Manju", 25, Arrays.asList("Java", ".Net")));
        list.add(new Student("Ram", 21, Arrays.asList("Python", "Java")));
        list.add(new Student("Siya", 25, Arrays.asList("Python", ".Net")));

        Set<String> collect = list.stream().flatMap(ss -> ss.getSubjects().stream()).collect(Collectors.toSet());

        list.stream().collect(Collectors.groupingBy(Student::getAge));

        String str = "abbceeeaab"; // 1a2b1c2e2a

        StringBuilder result = new StringBuilder();
        int count = 1;
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                count++;

            } else {

                result.append(count).append(str.charAt(i - 1))
                        .append(" ");
                count = 1;
            }}
            result.append(count).append(str.charAt(str.length() - 1));


             System.out.println(result.toString());
    }
}
