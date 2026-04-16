import java.util.*;

public class SortDescending {
    public static void main(String[] args) {

        List<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(5);
        numbers.add(25);
        numbers.add(15);

        Collections.sort(numbers, Collections.reverseOrder());

        System.out.println("Sorted list in descending order: " + numbers);
    }
}