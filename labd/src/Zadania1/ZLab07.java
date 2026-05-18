package Zadania1;

import java.util.Scanner;

public class ZLab07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Podaj temperaturę w \u00B0C: ");

        if (input.hasNext()) {
            String s = input.next();
            try {
                float celsius = Float.parseFloat(s.replace(',', '.'));
                float fahrenheit = celsius * 1.8f + 32;
                System.out.printf("Temperatura w Fahrenheitach: %.1f \u00B0F\n", fahrenheit);
            } catch (NumberFormatException e) {
                System.out.println("Błąd: podano niepoprawny format liczby.");
            }
        } else {
            System.out.println("Brak danych wejściowych.");
        }

        input.close();
    }
}
