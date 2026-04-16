public class tomeofHanoie {

    static void hano(int n, int A, int B, int C) {
        if (n == 1) {
            System.out.println("Move disk " + n + " from " + A + " to " + C);
            return;
        }

        hano(n - 1, A, C, B);
        System.out.println("Move disk " + n + " from " + A + " to " + C);
        hano(n - 1, B, A, C);
    }

    public static void main(String[] args) {
        hano(3, 1, 2, 3);   // Try with 3 disks
    }
}
