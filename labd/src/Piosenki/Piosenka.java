package Piosenki;

import java.util.Objects;

public class Piosenka {
    private String tytul;
    private String artysta;
    private int ocena;
    private int bpm;

    public Piosenka(String tytul, String artysta, int ocena, int bpm) {
        this.tytul = tytul;
        this.artysta = artysta;
        this.ocena = ocena;
        this.bpm = bpm;
    }
    public String getTytul() {
        return tytul;
    }
    public String getArtysta() {
        return artysta;
    }
    public int getOcena() {
        return ocena;
    }
    public int getBpm() {
        return bpm;
    }

    @Override
    public String toString() {
        return tytul + " " + artysta + " " + ocena + " " + bpm;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Piosenka piosenka = (Piosenka) o;

        return tytul.equals(piosenka.tytul) &&
                artysta.equals(piosenka.artysta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tytul, artysta);
    }

}
