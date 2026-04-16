import java.util.*;

public class stringast {

    public static void main(String[] args) {

        String[][] test = {
                {"listen", "silent"},
                {"hello", "world"},
                {"java", "ava"}
        };

        for (String[] pair : test) {
            if (isAnagram(pair[0], pair[1])) {
                System.out.println(pair[0] + " and " + pair[1] + " are anagrams");
            } else {
                System.out.println(pair[0] + " and " + pair[1] + " are not anagrams");
            }
        }
    }

    static boolean isAnagram(String str1, String str2) {
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        if (str1.length() != str2.length()) {
            return false;
        }

        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }
}
