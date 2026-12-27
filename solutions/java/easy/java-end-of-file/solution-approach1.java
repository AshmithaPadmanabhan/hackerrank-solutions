// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-end-of-file/problem?isFullScreen=true
// Problem     Java End-of-file
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-27, 10:18 p.m.
// Technique   scanner-has-next-loop
// Time        O(N)
// Space       O(1)
// Insight     The scanner object maintains an internal buffer that allows the program to detect the end-of-file condition dynamically while processing input line by line.
// Interview   Before: "I would read the input using a fixed-size array or a predefined count." After: "Using scanner.hasNext() allows for O(N) time complexity where N is the total number of lines, effectively handling an unknown input size until EOF is reached."
// Pitfalls    (1) Using scanner.next() instead of scanner.nextLine() would incorrectly split lines containing spaces.  (2) Failing to increment the line counter inside the loop results in incorrect line numbering for the output format.
// ──────────────────────────────────────────────────

import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int lineNumber = 1;

        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            System.out.println(lineNumber + " " + line);
            lineNumber++;
        }

        scanner.close();
    }
}
