
import java.util.*;
import java.util.stream.*;

public class sttream1 {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30);

        // Stream API: filter even numbers and multiply by 2
        List<Integer> result = numbers.stream()
                .filter(n -> n % 2 == 0)   // keep even numbers
                .map(n -> n * 2)           // multiply by 2
                .collect(Collectors.toList());

        System.out.println("Result: " + result);
    }
}