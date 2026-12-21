// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-stdin-stdout/problem?isFullScreen=true
// Problem     Java Stdin and Stdout II
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-21, 11:59 a.m.
// Technique   scanner-buffer-clearing
// Time        O(1)
// Space       O(1)
// Insight     The scanner consumes primitive tokens while leaving the newline character in the buffer, necessitating an explicit nextLine call to clear the buffer before reading the subsequent string.
// Interview   Before: "How do I read a string after an integer?" After: "Use nextInt to read the integer, then call nextLine to consume the trailing newline character before reading the string. This O(1) approach ensures the buffer is correctly positioned for the string input."
// Pitfalls    (1) Failing to consume the newline character after nextInt or nextDouble causes the subsequent nextLine call to return an empty string.  (2) Assuming nextLine reads the entire input stream rather than just the remainder of the current line.
// ──────────────────────────────────────────────────

import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int i = scan.nextInt();
        double d = scan.nextDouble();
        scan.nextLine();
        String s = scan.nextLine();

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);
    }
}
