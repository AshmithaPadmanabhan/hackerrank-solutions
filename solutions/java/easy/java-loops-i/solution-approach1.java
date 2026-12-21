// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-loops-i/problem?isFullScreen=true
// Problem     Java Loops I
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-21, 12:00 p.m.
// Technique   for-loop-multiplication-iteration
// Time        O(1)
// Space       O(1)
// Insight     The implementation iterates through the integer range [1, 10] to compute and print the product of the input N and the current loop index i.
// Interview   Before: "I would use a while loop to print the multiples." After: "A for loop is more idiomatic for a fixed range of 1 to 10, ensuring O(1) time complexity while strictly adhering to the problem's requirement of exactly ten multiples."
// Pitfalls    (1) Using an incorrect loop range, such as starting at 0 or ending before 10, violates the requirement to print exactly the first 10 multiples.
// ──────────────────────────────────────────────────

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;



public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(bufferedReader.readLine().trim());
        for (int i=1;i<=10;i++){
            System.out.println(N+" x "+i+" = "+N*i);
        }
        bufferedReader.close();
    }
}
