package hashset.com;

import java.util.Objects;

public class CustomSet {

    private  String  userName;
    private  int  userId;

    public CustomSet(String userName, int userId) {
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
        return "CustomSet{" +
                "userName='" + userName + '\'' +
                ", userId=" + userId +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CustomSet customSet = (CustomSet) o;
        return userId == customSet.userId && Objects.equals(userName, customSet.userName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userName, userId);
    }
}
