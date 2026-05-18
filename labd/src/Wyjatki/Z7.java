package Wyjatki;

import java.util.Scanner;

public class Z7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Wprowadź wyrażenie w formacie: liczba1 operator liczba2 (np. 8 + 3):");

        String s1 = input.next();
        String operator = input.next();
        String s2 = input.next();

        try {
            int a = Integer.parseInt(s1);
            int b = Integer.parseInt(s2);
            int wynik = 0;

            switch (operator) {
                case "+":
                    wynik = a + b;
                    break;
                case "-":
                    wynik = a - b;
                    break;
                case "*":
                    wynik = a * b;
                    break;
                case "/":
                    if (b == 0)
                        throw new ArithmeticException("Dzielenie przez 0");
                    wynik = a / b;
                    break;
                default:
                    System.out.println("Nieznany operator: " + operator);
                    input.close();
                    return;
            }

            System.out.printf("Wynik: %d %s %d = %d\n", a, operator, b, wynik);

        } catch (NumberFormatException e) {
            System.out.println("Błąd formatu liczby: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Błąd arytmetyczny: " + e.getMessage());
        }

        input.close();
    }
}
