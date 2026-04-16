
import java.util.*;
import java.util.stream.*;

public class numbersGreater{
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 55, 30, 80, 45, 90);

        List<Integer> result = list.stream()
                                   .filter(n -> n > 50)
                                   .collect(Collectors.toList());

        System.out.println(result);
    }
}
