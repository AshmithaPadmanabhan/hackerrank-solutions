// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-currency-formatter/problem?isFullScreen=true
// Problem     Java Currency Formatter
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-29, 09:48 p.m.
// Technique   locale-based-currency-formatting
// Time        O(1)
// Space       O(1)
// Insight     The solution utilizes the Java NumberFormat class with specific Locale instances to apply region-appropriate currency symbols and formatting rules to a double-precision input.
// Interview   Before: "How would you format a currency value for different countries?" After: "I use NumberFormat.getCurrencyInstance with specific Locales. For India, I construct a custom Locale(en, IN) since it lacks a built-in constant. This approach runs in O(1) time and space, effectively handling the formatting requirements for all four specified regions."
// Pitfalls    (1) Failing to construct the Indian Locale using the required language code 'en' and country code 'IN'.  (2) Assuming all countries have a built-in Locale constant in the Java standard library.  (3) Incorrectly formatting the output strings by omitting the required prefixes like 'US: ' or 'India: '.
// ──────────────────────────────────────────────────

import java.util.*;
import java.text.*;

public class Solution {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double payment = scanner.nextDouble();
        scanner.close();
        
        // Write your code here.
        String us = NumberFormat.getCurrencyInstance(Locale.US).format(payment);
        String india = NumberFormat.getCurrencyInstance(new Locale("en", "IN")).format(payment);
        String china = NumberFormat.getCurrencyInstance(Locale.CHINA).format(payment);
        String france = NumberFormat.getCurrencyInstance(Locale.FRANCE).format(payment);
                
        System.out.println("US: " + us);
        System.out.println("India: " + india);
        System.out.println("China: " + china);
        System.out.println("France: " + france);
    }
}
