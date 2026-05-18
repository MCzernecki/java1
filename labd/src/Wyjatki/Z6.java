package Wyjatki;

import java.util.Scanner;

public class Z6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Podaj pierwszą liczbę całkowitą: ");
        String s1 = input.next();
        System.out.print("Podaj drugą liczbę całkowitą: ");
        String s2 = input.next();

        try {
            int m = Integer.parseInt(s1);
            int n = Integer.parseInt(s2);

            int wynik = m / n;
            int reszta = m % n;

            System.out.printf("%d:%d = %d r. %d\n", m, n, wynik, reszta);
        } catch (NumberFormatException e) {
            System.out.println("Niepoprawny format liczby: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Dzielenie przez 0");
        }

        input.close();
    }
}
