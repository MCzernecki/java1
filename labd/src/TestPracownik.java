import java.util.Random;

public class TestPracownik {

    public static void main(String[] args) {

        Osoba[] obsluga = new Osoba[9];
        obsluga[0] = new Pracownik("Walldorf", 1500);
        obsluga[1] = new Pracownik(5000);
        obsluga[2] = new Pracownik();

        obsluga[3] = new Menadzer("Kowalski", 6000);
        obsluga[4] = new Menadzer(5500);
        obsluga[5] = new Menadzer();

        obsluga[6] = new Student("Nowak", "Matematyka");
        obsluga[7] = new Student("Fizyka");
        obsluga[8] = new Student();

        ((Menadzer)obsluga[3]).zmienBonus(4000);
        ((Menadzer)obsluga[4]).zmienBonus(3500);
        ((Menadzer)obsluga[5]).zmienBonus(6000);

        for (Osoba osoba : obsluga) {
            if (osoba instanceof Pracownik) {
                ((Pracownik) osoba).podniesPensje(5);
            }
        }
        for (Osoba osoba : obsluga) {
            System.out.println(osoba.getNazwisko()+": " + osoba.getOpis());

            if (osoba instanceof Menadzer) {
                System.out.println("Bonus: " + ((Menadzer) osoba).getBonus());
            } else if (osoba instanceof Student) {
                System.out.println("Kierunek: " + ((Student) osoba).getKierunek());
            }
        }

    }
}

abstract class Osoba {
    private String nazwisko;

    public Osoba() {
        this.nazwisko = "Domyślne";
    }

    public Osoba(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public abstract String getOpis();
}

class Pracownik extends Osoba  {
    private final String nazwisko = "Domyślne";
    private double pensja;
    private int id;
    private static int nastepnyId = 1;

    static {
        Random rand = new Random();
        nastepnyId = rand.nextInt(100);
    }

    {
        id = PrzyznajId();
    }

    Pracownik(String nazwisko, double pensja) {
        //this.nazwisko = nazwisko;
        this.pensja = pensja;
    }

    Pracownik() {
        this.pensja = 3000;
    }

    Pracownik(double pensja) {
        this("Domyślne", pensja);
    }

    public String getNazwisko() {
        return this.nazwisko;
    }

    public double getPensja() {
        return this.pensja;
    }

    public int getId() {
        return this.id;
    }

    public void setPensja(double pensja) {
        this.pensja = pensja;
    }

    public void podniesPensje(int procent) {
        this.pensja *= 1+(procent/100.0);
    }

    private static int PrzyznajId()
    {
        return nastepnyId++;
    }

    @Override
    public String toString() {
        return getClass().getName();
    }

    @Override
    public String getOpis() {
        return "Pracownik " + getNazwisko() + ", Pensja " + getPensja();
    }
}

class Menadzer extends Pracownik {
    private double bonus;

    public Menadzer() {
        super();
        this.bonus = 0;
    }

    public Menadzer(double pensja) {
        super(pensja);
        this.bonus = 0;
    }

    public Menadzer(String nazwisko, double pensja) {
        super(nazwisko, pensja);
        this.bonus = 0;
    }

    public void zmienBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public double getPensja() {
        return super.getPensja() + bonus;
    }

    public double getBonus() {
        return bonus;
    }

}

class Student extends Osoba {
    private String kierunek;

    public Student() {
        super();
        this.kierunek = "Informatyka Przemysłowa";
    }

    public Student(String kierunek) {
        super();
        this.kierunek = kierunek;
    }

    public Student(String nazwisko, String kierunek) {
        super(nazwisko);
        this.kierunek = kierunek;
    }

    public String getKierunek() {
        return kierunek;
    }

    @Override
    public String getOpis() {
        return "Student " + this.getNazwisko() + ", kierunek " + this.getKierunek();
    }
}