// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/welcome-to-java/problem?isFullScreen=true
// Problem     Welcome to Java!
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-21, 11:56 a.m.
// Technique   standard-output-printing
// Time        O(1)
// Space       O(1)
// Insight     The program executes two sequential print operations to standard output to display the required strings.
// Interview   Before: "How do I output text in Java?" After: "You use System.out.println to print to stdout, which runs in O(1) time and space. Note that the problem requires specific strings on separate lines, so ensure the newline character is included."
// Pitfalls    (1) Failing to match the exact string literals including punctuation and capitalization.  (2) Using System.out.print instead of System.out.println, which prevents the output from appearing on two separate lines as required.
// ──────────────────────────────────────────────────

public class Solution {

    public static void main(String[] args) {
        System.out.println("Hello, World.");
        System.out.print("Hello, Java.");
    }
}
