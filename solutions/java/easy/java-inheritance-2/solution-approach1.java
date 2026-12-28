// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-inheritance-2/problem?isFullScreen=true
// Problem     Java Inheritance II
// Difficulty  Easy
// Subdomain   Object Oriented Programming
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-28, 09:56 p.m.
// Technique   class-inheritance-extension
// Time        O(1)
// Space       O(1)
// Insight     The Adder class inherits the add method from the Arithmetic superclass, allowing it to perform integer addition without explicit redefinition.
// Interview   Before: "How do I reuse the add method in a subclass?" After: "By using the extends keyword, the Adder class inherits the O(1) time complexity add method from Arithmetic, satisfying the requirement to access superclass functionality without code duplication."
// Pitfalls    (1) Declaring the classes as public, which violates the specific constraint that classes should not be public.  (2) Failing to define the Arithmetic class with the required add method signature.  (3) Attempting to redefine the add method in the Adder class instead of relying on inheritance.
// ──────────────────────────────────────────────────


class Arithmetic{
    int add (int a,int b){
        int sum=a+b;
        return sum;
    }
}
class Adder extends Arithmetic{
    //no statement
}
//Write your code here

