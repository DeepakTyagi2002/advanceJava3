
interface MaxNumber {
    int compare(int a, int b);
}

public class Lambdaa {
    public static void main(String[] args) {

        MaxNumber max = (a, b) -> {
            if (a > b)
                return a;
            else
                return b;
        };

        int result = max.compare(1054, 200);
        System.out.println("Greater number = "+ result);
    }
}