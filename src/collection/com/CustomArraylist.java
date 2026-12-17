package collection.com;

public class CustomArraylist {

    private  String studentName;
    private  String studentDepartName;
    private  int studentAge;
    private  int studentId;

    public CustomArraylist(String studentName, String studentDepartName, int studentAge, int studentId) {
        this.studentName = studentName;
        this.studentDepartName = studentDepartName;
        this.studentAge = studentAge;
        this.studentId = studentId;

    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentDepartName() {
        return studentDepartName;
    }

    public void setStudentDepartName(String studentDepartName) {
        this.studentDepartName = studentDepartName;
    }

    public int getStudentAge() {
        return studentAge;
    }

    public void setStudentAge(int studentAge) {
        this.studentAge = studentAge;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    @Override
    public String toString() {
        return "CustomArraylist{" +
                "studentName='" + studentName + '\'' +
                ", studentDepartName='" + studentDepartName + '\'' +
                ", studentAge=" + studentAge +
                ", studentId=" + studentId +
                '}';
    }
}
