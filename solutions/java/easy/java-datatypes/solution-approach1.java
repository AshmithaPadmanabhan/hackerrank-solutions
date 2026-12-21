// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-datatypes/problem?isFullScreen=true
// Problem     Java Datatypes
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-21, 12:02 p.m.
// Technique   range-check-exception-handling
// Time        O(T)
// Space       O(1)
// Insight     The solution uses a try-catch block to identify inputs exceeding the capacity of a 64-bit long, while sequential conditional checks verify if the value fits within smaller signed integer primitive ranges.
// Pitfalls    (1) Failing to use the 'L' suffix for long literals in range comparisons can cause incorrect evaluation due to integer overflow.  (2) Assuming the input will always fit in a long, which ignores the requirement to handle arbitrarily large numbers that trigger an InputMismatchException.  (3) Printing the data types in the wrong order, as the problem explicitly requires ordering by size.
// ──────────────────────────────────────────────────

import java.util.*;
import java.io.*;

class Solution {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {

            try {
                long x = sc.nextLong();

                System.out.println(x + " can be fitted in:");

                if (x >= -128 && x <= 127)
                    System.out.println("* byte");

                if (x >= -32768 && x <= 32767)
                    System.out.println("* short");

                if (x >= -2147483648L && x <= 2147483647L)
                    System.out.println("* int");

                System.out.println("* long");

            }
            catch (Exception e) {
                System.out.println(sc.next() + " can't be fitted anywhere.");
            }
        }
        sc.close();
    }
}
