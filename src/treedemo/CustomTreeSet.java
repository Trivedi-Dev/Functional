package treedemo;

public class CustomTreeSet implements  Comparable<CustomTreeSet>{

    private  String userName;
    private  int userId;

    public CustomTreeSet(String userName, int userId) {
        this.userName = userName;
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "CustomTreeSet{" +
                "userName='" + userName + '\'' +
                ", userId=" + userId +
                '}';
    }


    @Override
    public int compareTo(CustomTreeSet o) {
        return o.getUserName().compareTo(this.getUserName());
    }
}
