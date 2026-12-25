// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-string-tokens/problem?isFullScreen=true
// Problem     Java String Tokens
// Difficulty  Easy
// Subdomain   Strings
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-25, 08:53 p.m.
// Technique   regex-based-string-split
// Time        O(N)
// Space       O(N)
// Insight     The implementation uses a regular expression to identify delimiters consisting of one or more non-alphabetic characters, effectively isolating contiguous sequences of English letters as tokens.
// Interview   Before: "I would iterate through the string character by character to build tokens." After: "Using String.split with the regex [ !,?._'@]+ is more efficient, achieving O(N) time complexity while correctly handling multiple consecutive delimiters and leading or trailing whitespace after trimming."
// Pitfalls    (1) Failing to handle empty input strings, which causes the split method to return an array containing an empty string instead of zero tokens.  (2) Neglecting to trim the input string, which results in an empty token at the start of the array if the input begins with a delimiter.  (3) Misinterpreting the regex delimiter, which must include all specified non-alphabetic characters to correctly isolate tokens.
// ──────────────────────────────────────────────────

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner scan = new Scanner(System.in);
        String s = scan.nextLine().trim();
        
        if (s.isEmpty()) {
            System.out.println(0);
        } else {
            String[] tokens = s.split("[ !,?._'@]+");
            System.out.println(tokens.length);
            for (String token : tokens) {
                System.out.println(token);
            }
        }
        
        scan.close();
    }
}

