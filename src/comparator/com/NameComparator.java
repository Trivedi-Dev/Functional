package comparator.com;

import java.util.Comparator;

public class NameComparator implements Comparator<CustomClass> {


    @Override
    public int compare(CustomClass o1, CustomClass o2) {
//        int id =Integer.compare(o1.getUserId(),o2.getUserId());
//        if(id!=0){
//            return id;
//        }
        return o1.getUserName().compareTo(o2.getUserName());

    }
}
