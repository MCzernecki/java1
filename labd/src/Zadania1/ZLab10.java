package Zadania1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ZLab10 {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("C:\\Users\\mateu\\Documents\\GitHub\\java\\labd\\dane.txt");
        Scanner input = null;

            input = new Scanner(f);



        while (input.hasNext()) {
            String imie = input.next();
            String nazwisko = input.next();
            int godziny = input.nextInt();
            double stawka = input.nextDouble();

            double wynagrodzenie = godziny * stawka;

            System.out.printf("%s %s %.2f\n", nazwisko, imie, wynagrodzenie);
        }

        input.close();
    }
}
