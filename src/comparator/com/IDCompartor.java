package comparator.com;

import java.util.Comparator;

public class IDCompartor implements Comparator<CustomClass> {


    @Override
    public int compare(CustomClass o1, CustomClass o2) {
        return o2.getUserId()-o1.getUserId();
    }
}
