
public class sldingw {

    public static void main(String[] args) {
 int[] arr = {3, 5, 4, 6, 4, 3, 5, 35, 33};
        int k = 3;

        int result = maxSum(arr, k);
        System.out.println("Maximum Sum of window size " + k + " is: " + result);
    }

    static int maxSum(int[] arr, int k) {

        int windowSum = 0;
        int maxSum = 0;

       
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        maxSum = windowSum;
        for (int i = k; i < arr.length; i++) {

            windowSum = windowSum - arr[i - k] + arr[i];

            if (windowSum > maxSum) {
                maxSum = windowSum;
            }
        }

        return maxSum;
    }
}

