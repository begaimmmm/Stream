import java.util.*;
import java.util.stream.*;

public class Task4 {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(5, 3, 8, 1, 9, 2, 7);

        List<Integer> sortedDesc = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(sortedDesc); // [9, 8, 7, 5, 3, 2, 1]
    }
}