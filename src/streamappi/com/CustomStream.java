package streamappi.com;

import java.util.Objects;

public class CustomStream {

    private String name;
    private  String gender;
    private  int id;
    private  int age;
    private  String department;
    private  double salary;

    public CustomStream(String name, String gender, int id, int age, String department, double salary) {
        this.name = name;
        this.gender = gender;
        this.id = id;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CustomStream that = (CustomStream) o;
        return id == that.id && age == that.age && Double.compare(salary, that.salary) == 0 && Objects.equals(name, that.name) && Objects.equals(gender, that.gender) && Objects.equals(department, that.department);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, gender, id, age, department, salary);
    }

    @Override
    public String toString() {
        return "CustomStream{" +
                "name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", id=" + id +
                ", age=" + age +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}
