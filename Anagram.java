import java.util.Arrays;

public class Anagram {
    public static boolean isAnagram(String s1, String s2) {
        s1 = s1.replace("\\s", "").toLowerCase();
        s2 = s2.replace("\\s", "").toLowerCase();
        if (s1.length() != s2.length())
            return false;
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }

    public static void main(String[] args) {
        String s1 = "Adarsh Singh is cool";
        String s2 = "Adarsh Singh is cool";
        System.out.println(isAnagram(s1, s2));

    }
}
