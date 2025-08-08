package org.example.COLLECTS.Asmnt.TreeSetCoparators;

import java.util.Comparator;

public class PubDateDescComparator implements Comparator {

    @Override
    public int compare(Object o1, Object o2) {
        int d1 = ((Book) o1).getYear(), d2 = ((Book) o2).getYear();

        if (d1 == d2) {
            return 0;
        } else if (d1 > d2) {
            return 1;
        } else {
            return -1;
        }
    }

}
