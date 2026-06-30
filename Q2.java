import java.util.*;

public class Q2 {

    static Map<Character, Integer> badCharTable(String pattern) {
        Map<Character, Integer> table = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            table.put(pattern.charAt(i), i);
        }

        return table;
    }

    static List<Integer> boyerMooreSearch(String text, String pattern) {

        int n = text.length();
        int m = pattern.length();

        List<Integer> matches = new ArrayList<>();

        Map<Character, Integer> badChar = badCharTable(pattern);

        int s = 0;

        while (s <= n - m) {

            int j = m - 1;

            while (j >= 0 &&
                    pattern.charAt(j) == text.charAt(s + j)) {
                j--;
            }

            if (j < 0) {
                matches.add(s);
                System.out.println("Pattern found at index " + s);

                if (s + m < n) {
                    char nextChar = text.charAt(s + m);
                    s += m - badChar.getOrDefault(nextChar, -1);
                } else {
                    s += 1;
                }
            } else {
                char bad = text.charAt(s + j);
                int shift = j - badChar.getOrDefault(bad, -1);
                s += Math.max(1, shift);
            }
        }

        return matches;
    }

    public static void main(String[] args) {

        String text =
                "Insertion sort typically has a smaller constant factor than merge sort";
        String pattern = "sort";

        System.out.println("=== Boyer-Moore String Matching ===");
        System.out.println("Text: " + text);
        System.out.println("Pattern: " + pattern);

        List<Integer> result =
                boyerMooreSearch(text, pattern);

        System.out.println("\nTotal occurrences found: "
                + result.size());

        System.out.println("Indices: " + result);
    }
}