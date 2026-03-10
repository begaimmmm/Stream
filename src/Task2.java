import java.util.*;
import java.util.stream.*;

public class Task2 {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("alice", "bob", "charlie", "diana");

        List<String> upperNames = names.stream()
                .map(s -> s.toUpperCase())
                .collect(Collectors.toList());

        System.out.println(upperNames); // [ALICE, BOB, CHARLIE, DIANA]
    }
}