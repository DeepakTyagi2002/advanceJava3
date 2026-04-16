import java.util.*;
import java.util.stream.*;

public class sorted {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("deepak", "rahul", "aman");

        List<String> upper = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(upper);
    }
}
