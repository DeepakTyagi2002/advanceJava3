import java.util.*;

public class count1{
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(5, 15, 25, 3, 12);

        long count = list.stream()
                .filter(n -> n > 10)
                .count();

        System.out.println("Count: " + count);
    }
}
