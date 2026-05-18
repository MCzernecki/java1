package Piosenki;

import java.util.Comparator;

public class TytulComparator implements Comparator<Piosenka> {
    @Override
    public int compare(Piosenka o1, Piosenka o2) {
        return o1.getTytul().compareTo(o2.getTytul());
    }
}
