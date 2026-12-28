// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-abstract-class/problem?isFullScreen=true
// Problem     Java Abstract Class
// Difficulty  Easy
// Subdomain   Object Oriented Programming
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-28, 10:04 p.m.
// Technique   concrete-class-inheritance
// Time        O(1)
// Space       O(1)
// Insight     The subclass MyBook provides a concrete implementation for the abstract setTitle method defined in the Book base class.
// Interview   Before: "How do I instantiate an abstract class?" After: "You cannot instantiate an abstract class directly; you must define a concrete subclass that implements all abstract methods, resulting in O(1) time and space complexity for this assignment."
// Pitfalls    (1) Failing to implement the abstract setTitle method results in a compilation error.  (2) Declaring the MyBook class as public violates the requirement that the class must not be public.  (3) Attempting to instantiate the Book class directly causes a compilation error because abstract classes cannot be instantiated.
// ──────────────────────────────────────────────────


class MyBook extends Book{
    void setTitle(String s){
        this.title=s;
    }
}
//Write MyBook class here

