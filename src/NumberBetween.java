
interface CheckNumber {
    boolean check(int num, int start, int end);
}

public class NumberBetween {
    public static void main(String[] args) {

        CheckNumber obj = (num, start, end) -> (num > start && num < end);

        int number = 1598;
        int a = 104;
        int b = 240;

        if (obj.check(number, a, b)) {
            System.out.println(number + " lies between " + a + " and " + b);
        } else {
            System.out.println(number + " does not lie between " + a + " and " + b);
        }
    }
}