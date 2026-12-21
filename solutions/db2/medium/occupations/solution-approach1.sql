-- ──────────────────────────────────────────────────
-- Link        https://www.hackerrank.com/challenges/occupations/problem?isFullScreen=true
-- Problem     Occupations
-- Difficulty  Medium
-- Subdomain   Advanced Select
-- Platform    HackerRank
-- Language    db2
-- Status      Accepted
-- Submitted   2026-12-21, 08:48 p.m.
-- Technique   conditional-aggregation-with-row-number
-- Time        O(N log N)
-- Space       O(N)
-- Insight     The solution assigns a sequential rank to each name within its occupation group, then pivots the data by grouping these ranks to align names across columns.
-- Interview   Before: "How would you pivot categorical data into columns?" After: "I use ROW_NUMBER to create a grouping key for each occupation, then aggregate using conditional MAX statements. This approach runs in O(N log N) time due to the sorting required for the window function."
-- Pitfalls    (1) Failing to use COALESCE or an equivalent function results in empty cells instead of the required NULL string.  (2) Incorrectly ordering the window function by Name prevents the alphabetical sorting required by the problem statement.  (3) Grouping by the wrong column or failing to group by the row number prevents the correct alignment of names across the four occupation columns.
-- ──────────────────────────────────────────────────


/*
    Enter your query here and follow these instructions:
    1. Please append a semicolon ";" at the end of the query and enter your query in a single line to avoid error.
    2. The AS keyword causes errors, so follow this convention: "Select t.Field From table1 t" instead of "select t.Field From table1 AS t"
    3. Type your code immediately after comment. Don't leave any blank line.
*/
SELECT
    COALESCE(MAX(CASE WHEN Occupation = 'Doctor' THEN Name END), 'NULL'),
    COALESCE(MAX(CASE WHEN Occupation = 'Professor' THEN Name END), 'NULL'),
    COALESCE(MAX(CASE WHEN Occupation = 'Singer' THEN Name END), 'NULL'),
    COALESCE(MAX(CASE WHEN Occupation = 'Actor' THEN Name END), 'NULL')
FROM (
    SELECT
        Name,
        Occupation,
        ROW_NUMBER() OVER (PARTITION BY Occupation ORDER BY Name) AS rn
    FROM OCCUPATIONS
) AS ranked
GROUP BY rn
ORDER BY rn;
