import java.util.ArrayList;

public class KMP {

    //LPS
    public static int[] buildLPS(String pattern) {
        int[] lps = new int[pattern.length()];
        int len = 0;
        int i = 1; // start at 1

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {  // If characters match, increase both index and current prefix length
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    //search pattern
    public static void KMPSearch(String text, String pattern) {
        int[] lps = buildLPS(pattern);
        int i = 0; //text
        int j = 0; //pattern
        ArrayList<Integer> results = new ArrayList<>();

        while (i < text.length()) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++; //move in text
                j++; //move in pattern
            }
            if (j == pattern.length()) { // If entire pattern is matched
                results.add(i - j);  // record start index
                j = lps[j - 1];  // continue using LPS
                //  mismatch occurs after some matches
            } else if (i < text.length() && text.charAt(i) != pattern.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        //print result
        System.out.println("Text: " + text);
        System.out.println("Pattern: " + pattern);
        System.out.println("Found at indexes: " + results + "\n");
    }
    //exampe
    public static void main(String[] args) {
        KMPSearch("abcab", "ab");

        KMPSearch("ababcabcabababd", "ababd");

        KMPSearch("aaaaabaaaaabaaaaabaaaaabaaaaab", "aaaaab");
    }
}
