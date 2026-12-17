package map.com;

import java.util.Objects;

public class MapCustom {

    private String userName;
    private  Double userSalary;
    private  int userAge;


    public MapCustom(String userName, Double userSalary, int userAge) {
        this.userName = userName;
        this.userSalary = userSalary;
        this.userAge = userAge;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Double getUserSalary() {
        return userSalary;
    }

    public void setUserSalary(Double userSalary) {
        this.userSalary = userSalary;
    }

    public int getUserAge() {
        return userAge;
    }

    public void setUserAge(int userAge) {
        this.userAge = userAge;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MapCustom mapCustom = (MapCustom) o;
        return userAge == mapCustom.userAge && Objects.equals(userName, mapCustom.userName) && Objects.equals(userSalary, mapCustom.userSalary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userName, userSalary, userAge);
    }

    @Override
    public String toString() {
        return "MapCustom{" +
                "userName='" + userName + '\'' +
                ", userSalary=" + userSalary +
                ", userAge=" + userAge +
                '}';
    }
}
