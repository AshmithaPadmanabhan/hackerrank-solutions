// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-loops/problem?isFullScreen=true
// Problem     Java Loops II
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-21, 12:01 p.m.
// Technique   iterative-geometric-series-summation
// Time        O(q * n)
// Space       O(1)
// Insight     The algorithm maintains a running sum by iteratively adding the next term of the geometric progression to the previous total for each of the n steps.
// Interview   Before: "I would calculate each term independently using a nested loop." After: "I optimized the calculation to O(q * n) by maintaining a running sum, which avoids redundant power calculations and ensures each of the n terms is computed in constant time per step."
// Pitfalls    (1) Using integer math for powers of two may cause overflow if n is large, though the problem constraints typically keep values within integer limits.  (2) Printing a trailing space after the final integer in the series might violate strict output formatting requirements in some environments.  (3) The use of Math.pow returns a double, requiring an explicit cast to int which could lead to precision issues if not handled carefully.
// ──────────────────────────────────────────────────

import java.util.*;
import java.io.*;

class Solution {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();

        for (int i = 0; i < t; i++) {
            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();

            int sum = a;

            for (int j = 0; j < n; j++) {
                sum = sum + (int)Math.pow(2, j) * b;
                System.out.print(sum + " ");
            }
            System.out.println();
        }
        in.close();
    }
}
