import java.util.*;
import java.util.stream.*;

public class task10 {
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        students.add(new Student("Amir",    "A1", 3.8));
        students.add(new Student("Dana ",   "A2", 3.2));
        students.add(new Student("Bekzat ",     "A1", 3.6));
        students.add(new Student("Zarina ",  "A2", 3.9));
        students.add(new Student("Nursultan ",  "A1", 2.9));
        students.add(new Student("Aigerim",   "A2", 3.7));
        students.add(new Student("Erlan ","A1", 4.0));
        students.add(new Student("Madina ","A2", 3.1));
        students.add(new Student("Ruslan ",  "A1", 3.5));
        students.add(new Student("Saltanat","A2", 2.8));

        // Первые 3 студента у которых GPA > 3.5
        List<Student> top3 = students.stream()
                .filter(s -> s.gpa > 3.5)
                .limit(3)
                .collect(Collectors.toList());

        System.out.println(top3);
    }
}