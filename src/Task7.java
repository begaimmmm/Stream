import java.util.*;
import java.util.stream.*;

public class Task7 {
    public static void main(String[] args) {

        List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry", "Mango");

        String result = fruits.stream()
                .collect(Collectors.joining(", "));

        System.out.println(result); // Apple, Banana, Cherry, Mango
    }
}