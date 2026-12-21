// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-output-formatting/problem?isFullScreen=true
// Problem     Java Output Formatting
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-21, 11:59 a.m.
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



