// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-string-reverse/problem?isFullScreen=true
// Problem     Java String Reverse
// Difficulty  Easy
// Subdomain   Strings
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-25, 08:44 p.m.
// Technique   string-reversal-concatenation
// Time        O(n^2)
// Space       O(n)
// Insight     The implementation constructs a reversed string by iteratively appending characters to a new string object, which results in quadratic time complexity due to immutable string concatenation in Java.
// Interview   Before: "I will reverse the string by iterating backwards and appending to a new string." After: "While this approach is intuitive, it runs in O(n^2) time because each concatenation creates a new string object. For large inputs, using StringBuilder would achieve O(n) time and space complexity."
// Pitfalls    (1) Using string concatenation inside a loop creates multiple intermediate string objects, leading to O(n^2) time complexity.  (2) The solution assumes the input string contains only lowercase English letters as per the problem constraints.
// ──────────────────────────────────────────────────

import java.io.*;
import java.util.*;
import java.lang.*;

public class Solution {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        String B="";
        for (int i=A.length()-1;i>=0;i--){
            B=B+A.charAt(i);
        }
        if (A.equals(B)){
            System.out.print("Yes");
        }
        else{
            System.out.print("No");
        }
    }
}



