// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-output-formatting/problem?isFullScreen=true
// Problem     Java Output Formatting
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-21, 11:59 a.m.
// Technique   manual-string-padding-and-digit-counting
// Time        O(1)
// Space       O(1)
// Insight     The implementation manually calculates string length and integer digit count to apply padding logic instead of using standard printf format specifiers.
// Interview   Before: "How would you format this output?" After: "I would use printf with flags like %-15s and %03d for O(1) time and space, though this manual approach handles the three-digit requirement by counting digits via modulo arithmetic."
// Pitfalls    (1) The manual digit counting logic fails for the integer 0 because the while loop condition x1 > 0 skips it.  (2) The manual padding logic assumes the input string length is always less than 15, which may cause negative loop iterations if violated.  (3) The logic uses println inside the loop, which may cause formatting issues if the output requirements change to require specific line endings.
// ──────────────────────────────────────────────────

import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.println("================================");
            for(int i=0;i<3;i++){
                String s1=sc.next();
                int x=sc.nextInt();
                System.out.print(s1);
                for (int j=0;j<(15-s1.length());j++){
                    System.out.print(" ");
                }
                int x1=x;
                int s=0;
                while (x1>0){
                    int m=x1%10;
                    s=s+1;
                    x1=x1/10;
                }
                if (s<3 && s==1){
                    System.out.print("00"+x);
                }
                else if (s==2){
                    System.out.println("0"+x);
                }
                else if (s==0){
                    System.out.println("000");
                }
                else{
                    System.out.println(x);
                }
            }
            System.out.println("================================");

    }
}



