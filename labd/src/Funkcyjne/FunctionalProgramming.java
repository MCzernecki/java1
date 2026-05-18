package Funkcyjne;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class FunctionalProgramming {

    @Test
    public void classicProgrammingExample() {
        List<String> names = Arrays.asList("Przemysław", "Dorota", "Mateusz", "Karol");
        long counter = 0;
        for (String name : names) {
            if (name.length()>6) {
                counter++;
            }
        }
        System.out.println(counter);
    }

    @Test
    public void FunctionalProgrammingExample() {
        List<String> names = Arrays.asList("Przemysław", "Dorota", "Mateusz", "Karol");
        long counter = names.stream().filter(name -> name.length()>6).count();
        System.out.println(counter);
    }
}
