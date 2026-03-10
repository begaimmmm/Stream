import java.util.*;
import java.util.stream.*;

public class Task6 {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 5, 1);

        List<Integer> noDuplicates = numbers.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println(noDuplicates); // [1, 2, 3, 4, 5]
    }
}