package Wyjatki;

import java.util.Scanner;

public class Z3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int suma = 0;
        int licznik = 0;

        System.out.println("Podaj 5 liczb całkowitych:");

        while (licznik < 5) {
            System.out.print("[" + (licznik + 1) + "/5]: ");

            if (input.hasNextInt()) {
                int liczba = input.nextInt();
                suma += liczba;
                licznik++;
            } else {
                String odrzucony = input.next();
                System.out.println("Pominięto \"" + odrzucony + "\" – to nie jest liczba całkowita.");
            }
        }

        System.out.println("Suma pięciu liczb całkowitych wynosi: " + suma);
        input.close();
    }
}
