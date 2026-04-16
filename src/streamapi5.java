import java.util.*;
import java.util.stream.*;

class Student {
    String name;

    Student(String name) {
        this.name = name;
    }
}

public class streamapi5 {
    public static void main(String[] args) {
        List<Student> list = Arrays.asList(
            new Student("Alice"),
            new Student("Bob"),
            new Student("Charlie")
        );

        List<String> names = list.stream()
                                 .map(s -> s.name)
                                 .collect(Collectors.toList());

        System.out.println(names);
    }
}
