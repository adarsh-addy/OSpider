import java.util.*;

public class MaxNonRepeatingSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        String result = findMaxNonRepeatingSubstring(s);
        System.out.println("Longest non-repeating substring: " + result);
        System.out.println("Length: " + result.length());
        
        sc.close();
    }

    public static String findMaxNonRepeatingSubstring(String s) {
        int start = 0, maxLen = 0;
        int startOfMax = 0;
        Map<Character, Integer> map = new HashMap<>();

        for (int end = 0; end < s.length(); end++) {
            char ch = s.charAt(end);

            // If the character is already in the map and within the current window
            if (map.containsKey(ch) && map.get(ch) >= start) {
                start = map.get(ch) + 1;
            }

            // Update the latest index of this character
            map.put(ch, end);

            // Update max length and substring start position
            if (end - start + 1 > maxLen) {
                maxLen = end - start + 1;
                startOfMax = start;
            }
        }

        return s.substring(startOfMax, startOfMax + maxLen);
    }
}
