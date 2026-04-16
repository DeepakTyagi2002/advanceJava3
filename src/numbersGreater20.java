import java.util.*;
import java.util.stream.*;

public class numbersGreater20 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(-10, 5, 25, 30, -3, 15, 50);

        List<Integer> result = list.stream()
                                   .filter(n -> n > 20)
                                   .collect(Collectors.toList());

        System.out.println(result);
    }
}