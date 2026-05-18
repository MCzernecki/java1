package Wyjatki;

import java.util.Scanner;

public class Z2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int suma = 0;
        int licznik = 0;

        while (licznik < 5) {
            System.out.print("Podaj liczbę całkowitą (" + (licznik + 1) + "/5): ");
            String tekst = input.next();

            try {
                int liczba = Integer.parseInt(tekst);
                suma += liczba;
                licznik++;
            } catch (NumberFormatException e) {
                System.out.println("Błąd: \"" + tekst + "\" to nie jest liczba całkowita. Spróbuj ponownie.");
            }
        }

        System.out.println("Suma pięciu liczb całkowitych wynosi: " + suma);
        input.close();
    }
}
