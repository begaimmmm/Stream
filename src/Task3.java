import java.util.*;
import java.util.stream.*;

public class Task3 {
    public static void main(String[] args) {

        List<String> words = Arrays.asList("Apple", "Banana", "Avocado", "Cherry", "Apricot");
        String letter = "A";

        long count = words.stream()
                .filter(w -> w.startsWith(letter))
                .count();

        System.out.println("Count: " + count); // Count: 3
    }
}