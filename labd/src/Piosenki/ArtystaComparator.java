package Piosenki;

import java.util.Comparator;

public class ArtystaComparator implements Comparator<Piosenka> {
    @Override
    public int compare(Piosenka o1, Piosenka o2) {
        return o1.getArtysta().compareTo(o2.getArtysta());
    }
}
