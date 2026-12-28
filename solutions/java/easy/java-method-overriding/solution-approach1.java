// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-method-overriding/problem?isFullScreen=true
// Problem     Java Method Overriding
// Difficulty  Easy
// Subdomain   Object Oriented Programming
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-28, 10:07 p.m.
// Technique   method-overriding
// Time        O(1)
// Space       O(1)
// Insight     The subclass provides a specialized implementation of the inherited method while maintaining the exact signature required for polymorphism.
// Interview   Before: "How do I modify the output of a superclass method in a subclass?" After: "By overriding the method with the @Override annotation, I ensure the subclass logic executes at runtime with O(1) complexity, correctly replacing the placeholder value while preserving the superclass structure."
// Pitfalls    (1) Failing to use the @Override annotation, which prevents the compiler from verifying that the method signature matches the superclass.  (2) Changing the return type or parameter list, which results in method overloading rather than overriding.
// ──────────────────────────────────────────────────


    @Override
    void getNumberOfTeamMembers() {
        System.out.println("Each team has 11 players in " + getName());
    }
    // Write your overridden getNumberOfTeamMembers method here

