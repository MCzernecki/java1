package Piosenki;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Piosenki {
    public static void main(String[] args) {
        /* Zad 1
        List<String> listaTytulow = new ArrayList<>();

        try (Scanner sc = new Scanner(new File("ListaPiosenek.txt"))) {
            while (sc.hasNextLine()) {
                String linia = sc.nextLine();
                String[] dane = linia.split("/");
                if(dane.length>=1){
                    listaTytulow.add(dane[0]);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Nie znaleziono pliku");
            return;
        }

        Collections.sort(listaTytulow);
        System.out.println("Posortowana lista piosenek: ");
        for (String tytul : listaTytulow) {
            System.out.println(tytul);
        }

        Zad 2
        List<Piosenka> lista = new ArrayList<>();

        try(Scanner sc = new Scanner(new File("ListaPiosenek.txt"))) {
            while(sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] dane = line.split("/");
                if(dane.length == 4) {
                    String tytul = dane[0].trim();
                    String artysta = dane[1].trim();
                    int ocena = Integer.parseInt(dane[2].trim());
                    int bpm = Integer.parseInt(dane[3].trim());

                    lista.add(new Piosenka(tytul, artysta, ocena, bpm));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Nie znaleziono pliku");
            return;
        }
        System.out.println("Lista:");
        for(Piosenka p : lista) {
            System.out.println(p);
        }

        Collections.sort(lista);

        System.out.println("Lista po sortowaniu");
        for(Piosenka p : lista) {
            System.out.println(p);
        }

        Zad 3
        List<Piosenka> lista = new ArrayList<>();

        try(Scanner sc = new Scanner(new File("ListaPiosenek.txt"))) {
            while(sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] dane = line.split("/");
                if(dane.length == 4) {
                    String tytul = dane[0].trim();
                    String artysta = dane[1].trim();
                    int ocena = Integer.parseInt(dane[2].trim());
                    int bpm = Integer.parseInt(dane[3].trim());

                    lista.add(new Piosenka(tytul, artysta, ocena, bpm));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Nie znaleziono pliku");
            return;
        }

        System.out.println("Lista");
        for (Piosenka p : lista) {
            System.out.println(p);
        }

        Collections.sort(lista, new TytulComparator());
        System.out.println("Lista sortowana po tytule");
        for (Piosenka p : lista) {
            System.out.println(p);
        }

        Collections.sort(lista, new ArtystaComparator());
        System.out.println("Lista sortowana po artyscie");
        for (Piosenka p : lista) {
            System.out.println(p);
        }

        Zad 4 i 5 */
        List<Piosenka> lista = new  ArrayList<Piosenka>();

        try (Scanner sc = new Scanner(new File("ListaPiosenek.txt"))) {
            while (sc.hasNextLine()) {
                String linia = sc.nextLine();
                String[] dane = linia.split("/");
                if (dane.length == 4) {
                    String tytul = dane[0].trim();
                    String artysta = dane[1].trim();
                    int ocena = Integer.parseInt(dane[2].trim());
                    int bpm = Integer.parseInt(dane[3].trim());

                    lista.add(new Piosenka(tytul, artysta, ocena, bpm));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Nie znaleziono pliku");
            return;
        }

        System.out.println("Lista");
        for (Piosenka p : lista) {
            System.out.println(p);
        }

        Set<Piosenka> unikalne = new HashSet<Piosenka>();
        unikalne.addAll(lista);

        System.out.println("Lista bez powtorzen");
        for (Piosenka p : unikalne) {
            System.out.println(p);
        }

        Set<Piosenka> treeSet = new TreeSet<>(new ArtystaComparator());
        treeSet.addAll(lista);

        System.out.println("TreeSet ");
        for (Piosenka p : treeSet) {
            System.out.println(p);
        }

    }
}
