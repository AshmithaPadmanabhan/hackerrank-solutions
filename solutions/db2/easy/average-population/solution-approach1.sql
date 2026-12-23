-- ──────────────────────────────────────────────────
-- Link        https://www.hackerrank.com/challenges/average-population/problem?isFullScreen=true
-- Problem     Average Population
-- Difficulty  Easy
-- Subdomain   Aggregation
-- Platform    HackerRank
-- Language    db2
-- Status      Accepted
-- Submitted   2026-12-23, 09:02 p.m.
-- Technique   aggregate-floor-function
-- Time        O(N)
-- Space       O(1)
-- Insight     The query calculates the arithmetic mean of the population column and applies the floor function to truncate the result to the nearest integer.
-- Interview   Before: "How would you calculate the average population and round it down?" After: "I use the AVG aggregate function combined with the FLOOR function to ensure the result is rounded down, achieving O(N) time complexity where N is the number of rows in the CITY table."
-- Pitfalls    (1) Using ROUND instead of FLOOR, which would round to the nearest integer rather than rounding down as required by the problem statement.  (2) Assuming the average calculation handles null values differently than the standard SQL AVG function, which ignores nulls in the population column.
-- ──────────────────────────────────────────────────


/*
    Enter your query here and follow these instructions:
    1. Please append a semicolon ";" at the end of the query and enter your query in a single line to avoid error.
    2. The AS keyword causes errors, so follow this convention: "Select t.Field From table1 t" instead of "select t.Field From table1 AS t"
    3. Type your code immediately after comment. Don't leave any blank line.
*/
select floor(avg(population)) from city;
