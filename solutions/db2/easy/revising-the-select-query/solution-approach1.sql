-- ──────────────────────────────────────────────────
-- Link        https://www.hackerrank.com/challenges/revising-the-select-query/problem?isFullScreen=true
-- Problem     Revising the Select Query I
-- Difficulty  Easy
-- Subdomain   Basic Select
-- Platform    HackerRank
-- Language    db2
-- Status      Accepted
-- Submitted   2026-12-21, 12:05 p.m.
-- Technique   conditional-select-query
-- Time        O(N)
-- Space       O(N)
-- Insight     The query filters the CITY table by applying a logical conjunction to the CountryCode and Population columns to retrieve all matching records.
-- Interview   Before: "I would iterate through the table and check each row manually." After: "Using a SQL SELECT statement with a WHERE clause allows the database engine to perform an O(N) scan efficiently, filtering for the USA CountryCode and populations exceeding 100,000 in one pass."
-- Pitfalls    (1) Failing to use the exact string literal 'USA' for the CountryCode column.  (2) Using an incorrect comparison operator like >= instead of the strictly greater than > requirement for population.  (3) Omitting the AND operator, which would result in an incorrect logical union of conditions.
-- ──────────────────────────────────────────────────


/*
    Enter your query here and follow these instructions:
    1. Please append a semicolon ";" at the end of the query and enter your query in a single line to avoid error.
    2. The AS keyword causes errors, so follow this convention: "Select t.Field From table1 t" instead of "select t.Field From table1 AS t"
    3. Type your code immediately after comment. Don't leave any blank line.
*/
select * from city where countrycode = 'USA' and 
population > 100000;
