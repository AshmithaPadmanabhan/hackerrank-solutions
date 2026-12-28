// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-inheritance-1/problem?isFullScreen=true
// Problem     Java Inheritance I
// Difficulty  Easy
// Subdomain   Object Oriented Programming
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-28, 09:52 p.m.
// Technique   class-inheritance-extension
// Time        O(1)
// Space       O(1)
// Insight     The Bird class inherits the walk method from the Animal class while defining its own fly and sing methods to extend functionality.
// Interview   Before: "How do you add methods to a subclass?" After: "You define the new methods directly within the subclass body, which maintains O(1) time and space complexity for method access while leveraging existing parent class logic."
// Pitfalls    (1) Failing to use the extends keyword prevents the Bird class from accessing the walk method defined in the Animal class.  (2) Defining the sing method outside the Bird class scope results in a compilation error.
// ──────────────────────────────────────────────────


class Bird extends Animal{
	void fly(){
		System.out.println("I am flying");
	}
    void sing(){
        System.out.println("I am singing");
    }
}

