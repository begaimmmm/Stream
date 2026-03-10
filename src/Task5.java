import java.util.*;
import java.util.stream.*;

public class Task5 {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(5, 3, 8, 1, 9, 2, 7);

        int max = numbers.stream()
                .mapToInt(n -> n)
                .max()
                .getAsInt();

        int min = numbers.stream()
                .mapToInt(n -> n)
                .min()
                .getAsInt();

        System.out.println("Max: " + max); // Max: 9
        System.out.println("Min: " + min); // Min: 1
    }
}