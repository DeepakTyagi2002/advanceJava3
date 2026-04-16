import java.util.Scanner;



public class Searching {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
       int[] arr = {10, 25, 30, 45, 50, 60, 75, 80, 95, 100};
        System.out.print("Enter number to search: ");
      int key = sc.nextInt();



        boolean found = false;



        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == key) {

                System.out.println(key + " found at index " + i);

                found = true;

                break;

            }

        }



        if (!found) {

            System.out.println(key + " not found in the array.");

        }



        sc.close();

    }



}          