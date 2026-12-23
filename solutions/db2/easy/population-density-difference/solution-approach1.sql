-- ──────────────────────────────────────────────────
-- Link        https://www.hackerrank.com/challenges/population-density-difference/problem?isFullScreen=true
-- Problem     Population Density Difference
-- Difficulty  Easy
-- Subdomain   Aggregation
-- Platform    HackerRank
-- Language    db2
-- Status      Accepted
-- Submitted   2026-12-23, 09:06 p.m.
-- Technique   aggregate-function-difference
-- Time        O(N)
-- Space       O(1)
-- Insight     The query calculates the absolute difference between the maximum and minimum values of the population column across all rows in the CITY table.
-- Interview   Before: "How would you find the range of a numerical column?" After: "I would use the MAX and MIN aggregate functions to find the bounds, then subtract them. This approach runs in O(N) time as it requires a full scan of the table to determine the extreme values."
-- Pitfalls    (1) Failing to account for potential null values in the population column which might affect aggregate results.  (2) Assuming the table contains at least two rows, as the difference is undefined or zero for single-row tables.
-- ──────────────────────────────────────────────────


/*
    Enter your query here and follow these instructions:
    1. Please append a semicolon ";" at the end of the query and enter your query in a single line to avoid error.
    2. The AS keyword causes errors, so follow this convention: "Select t.Field From table1 t" instead of "select t.Field From table1 AS t"
    3. Type your code immediately after comment. Don't leave any blank line.
*/
select abs(max(population)-min(population)) from city;
