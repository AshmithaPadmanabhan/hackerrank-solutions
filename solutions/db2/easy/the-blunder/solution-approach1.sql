-- ──────────────────────────────────────────────────
-- Link        https://www.hackerrank.com/challenges/the-blunder/problem?isFullScreen=true
-- Problem     The Blunder
-- Difficulty  Easy
-- Subdomain   Aggregation
-- Platform    HackerRank
-- Language    db2
-- Status      Accepted
-- Submitted   2026-12-23, 09:09 p.m.
-- Technique   string-replacement-aggregation
-- Time        O(N)
-- Space       O(1)
-- Insight     The query calculates the difference between the actual average salary and the average salary computed after removing all '0' characters from the string representation of each salary.
-- Interview   Before: "How would you calculate the difference between two averages where one involves a data transformation?" After: "I cast the salary to a string, use REPLACE to strip zeros, then cast back to double for the average. This O(N) approach handles the transformation efficiently while ensuring precision for the final CEIL rounding."
-- Pitfalls    (1) Failing to cast the salary to a string before applying the REPLACE function.  (2) Neglecting to cast the result of the REPLACE function back to a numeric type before calculating the average.  (3) Rounding the individual averages instead of rounding the final difference as required by the problem statement.
-- ──────────────────────────────────────────────────


/*
    Enter your query here and follow these instructions:
    1. Please append a semicolon ";" at the end of the query and enter your query in a single line to avoid error.
    2. The AS keyword causes errors, so follow this convention: "Select t.Field From table1 t" instead of "select t.Field From table1 AS t"
    3. Type your code immediately after comment. Don't leave any blank line.
*/
SELECT CAST(CEIL(AVG(CAST(Salary AS DOUBLE)) - AVG(CAST(REPLACE(CAST(Salary AS VARCHAR(20)), '0', '') AS DOUBLE))) AS INT) FROM EMPLOYEES;
