public class Student {
    String name;
    String group;
    double gpa;

    Student(String name, String group, double gpa) {
        this.name = name;
        this.group = group;
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return name + " (" + group + ", GPA: " + gpa + ")";
    }
}