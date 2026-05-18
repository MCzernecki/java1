package Wyjatki;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Z1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double liczba;

        while (true) {
            System.out.print("Podaj liczbę zmiennoprzecinkową: ");
            try {
                liczba = input.nextDouble();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Błąd: to nie jest poprawna liczba. Spróbuj ponownie.");
                input.next();
            }
        }

        System.out.println("Poprawnie wczytano liczbę: " + liczba);
        input.close();
    }
}
