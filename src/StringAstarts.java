import java.util.*;
import java.util.stream.*;

public class StringAstarts {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("India", "USA", "China", "Canada", "Australia");

        List<String> result = list.stream()
                                  .filter(s -> s.endsWith("A"))
                                  .collect(Collectors.toList());

        System.out.println(result);
    }
}
