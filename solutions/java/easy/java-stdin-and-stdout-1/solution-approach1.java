// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-stdin-and-stdout-1/problem?isFullScreen=true
// Problem      Java Stdin and Stdout I
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-21, 11:57 a.m.
// Technique   scanner-sequential-input-reading
// Time        O(1)
// Space       O(1)
// Insight     The implementation utilizes the Scanner class to sequentially extract three integer tokens from the standard input stream and prints each on a new line.
// Interview   Before: "How do you handle multiple lines of input in Java?" After: "You can use the Scanner class to read tokens sequentially. This approach runs in O(1) time and O(1) space, effectively processing the three required integers from stdin as specified in the problem constraints."
// Pitfalls    (1) Failing to account for the exact number of integers required by the problem statement.  (2) Using nextLine instead of nextInt, which may cause issues with trailing newline characters in the input buffer.
// ──────────────────────────────────────────────────

import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        int c = scan.nextInt();
        System.out.println(a);
        System.out.println(b);
        System.out.print(c);
    }
}
