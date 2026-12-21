// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-if-else/problem?isFullScreen=true
// Problem     Java If-Else
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-21, 11:58 a.m.
// Technique   conditional-branching-logic
// Time        O(1)
// Space       O(1)
// Insight     The solution categorizes the integer based on parity and specific inclusive range thresholds defined by the problem statement.
// Interview   Before: "I would use a series of if-else statements to check the parity and range of the input." After: "The implementation uses O(1) time and space to evaluate the four distinct conditions, ensuring correct classification for all positive integers N."
// Pitfalls    (1) Failing to account for the inclusive nature of the ranges 2-5 and 6-20.  (2) Incorrectly ordering the conditional checks, which could lead to overlapping logic errors.  (3) Neglecting the requirement to print 'Not Weird' for even numbers greater than 20.
// ──────────────────────────────────────────────────

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class Solution {



    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int N = scanner.nextInt();
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");
        if (N%2!=0)
        System.out.print("Weird");
        else if (N%2==0 && N>=2 && N<=5)
        System.out.print("Not Weird");
        else if (N%2==0 && N>=6 && N<=20)
        System.out.print("Weird");
        else if (N>20)
        System.out.print("Not Weird");
        scanner.close();
    }
}
