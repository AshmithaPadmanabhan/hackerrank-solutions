-- ──────────────────────────────────────────────────
-- Link        https://www.hackerrank.com/challenges/revising-the-select-query-2/problem?isFullScreen=true
-- Problem     Revising the Select Query II
-- Difficulty  Easy
-- Subdomain   Basic Select
-- Platform    HackerRank
-- Language    db2
-- Status      Accepted
-- Submitted   2026-12-21, 12:05 p.m.
-- Technique   conditional-column-projection
-- Time        O(N)
-- Space       O(1)
-- Insight     The query filters the dataset by applying a conjunctive predicate on the CountryCode and Population columns before projecting the Name attribute.
-- Interview   Before: "How do I retrieve specific city names based on multiple criteria?" After: "Use a SELECT statement with a WHERE clause combining the CountryCode and Population filters. This runs in O(N) time, where N is the number of rows in the CITY table, ensuring only records matching the USA and 120000 threshold are returned."
-- Pitfalls    (1) Failing to use the exact string literal 'USA' for the CountryCode column.  (2) Using an incorrect comparison operator for the population threshold instead of the strictly greater than 120000 requirement.
-- ──────────────────────────────────────────────────


/*
    Enter your query here and follow these instructions:
    1. Please append a semicolon ";" at the end of the query and enter your query in a single line to avoid error.
    2. The AS keyword causes errors, so follow this convention: "Select t.Field From table1 t" instead of "select t.Field From table1 AS t"
    3. Type your code immediately after comment. Don't leave any blank line.
*/
select Name from CITY where COUNTRYCODE='USA' and POPULATION>120000;
