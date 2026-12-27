// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-static-initializer-block/problem?isFullScreen=true
// Problem     Java Static Initializer Block
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-27, 10:21 p.m.
// Technique   static-initializer-exception-handling
// Time        O(1)
// Space       O(1)
// Insight     The static initializer block executes during class loading to validate input parameters and manage the flag state before the main method runs.
// Pitfalls    (1) Failing to print the exact exception message string required by the problem statement.  (2) Neglecting that the static block executes before the main method, potentially causing unexpected side effects if not carefully managed.  (3) Incorrectly assuming the program should terminate immediately upon throwing the exception instead of catching it to print the required output.
// ──────────────────────────────────────────────────


    static Scanner scanner = new Scanner(System.in);
    static int B = scanner.nextInt();
    static int H = scanner.nextInt();
    static boolean flag = true;

    static {
        try {
            if (B <= 0 || H <= 0) {
                flag = false;
                throw new Exception("Breadth and height must be positive");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
