// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-interface/problem?isFullScreen=true
// Problem     Java Interface
// Difficulty  Easy
// Subdomain   Object Oriented Programming
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-29, 09:41 p.m.
// Technique   linear-scan-divisor-sum
// Time        O(n)
// Space       O(1)
// Insight     The implementation iterates through all integers from one to n, accumulating the value of each integer that divides n without a remainder.
// Interview   Before: "How would you calculate the sum of divisors for a given integer?" After: "I iterate from 1 to n, checking divisibility with the modulo operator. This O(n) approach is efficient given the constraint n ≤ 1000."
// Pitfalls    (1) Failing to include n itself as a divisor, as the loop condition i <= n correctly accounts for the number being divisible by itself.  (2) Declaring the class as public, which violates the specific requirement that the MyCalculator class must not be public.
// ──────────────────────────────────────────────────


class MyCalculator implements AdvancedArithmetic {
    @Override
    public int divisor_sum(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }
        return sum;
    }
}
//Write your code here

