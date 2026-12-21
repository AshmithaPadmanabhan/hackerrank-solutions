-- ──────────────────────────────────────────────────
-- Link        https://www.hackerrank.com/challenges/weather-observation-station-1/problem?isFullScreen=true
-- Problem     Weather Observation Station 1
-- Difficulty  Easy
-- Subdomain   Basic Select
-- Platform    HackerRank
-- Language    db2
-- Status      Accepted
-- Submitted   2026-12-21, 12:08 p.m.
-- Technique   simple-select-projection
-- Time        O(N)
-- Space       O(N)
-- Insight     The query retrieves all rows from the STATION table by projecting only the CITY and STATE columns.
-- Interview   Before: "I need to filter the station data." After: "The query performs a full table scan with O(N) time complexity to retrieve all city and state pairs from the STATION table."
-- Pitfalls    (1) Selecting columns not present in the STATION table schema will cause a compilation error.  (2) Omitting the required columns CITY or STATE results in an incorrect output format.
-- ──────────────────────────────────────────────────


/*
    Enter your query here and follow these instructions:
    1. Please append a semicolon ";" at the end of the query and enter your query in a single line to avoid error.
    2. The AS keyword causes errors, so follow this convention: "Select t.Field From table1 t" instead of "select t.Field From table1 AS t"
    3. Type your code immediately after comment. Don't leave any blank line.
*/
select city,state from station ;
