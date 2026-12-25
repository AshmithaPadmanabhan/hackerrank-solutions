// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-anagrams/problem?isFullScreen=true
// Problem     Java Anagrams
// Difficulty  Easy
// Subdomain   Strings
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-25, 08:51 p.m.
// Technique   frequency-array-counter
// Time        O(n)
// Space       O(1)
// Insight     The algorithm verifies anagram status by incrementing counts for characters in the first string and decrementing for the second, ensuring all net frequencies are zero.
// Interview   Before: "I would sort both strings and compare them." After: "Sorting takes O(n log n), but using a frequency array reduces the time complexity to O(n) with O(1) space, as the alphabet size is constant at 26."
// Pitfalls    (1) Failing to handle the case-insensitive requirement by not converting both strings to lowercase before processing.  (2) Assuming the strings have equal lengths without checking, which causes an IndexOutOfBoundsException if the lengths differ.  (3) Neglecting to verify that all frequency counts return to zero, which is necessary to confirm identical character distributions.
// ──────────────────────────────────────────────────



    static boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) {
        return false;
        }
        a = a.toLowerCase();
        b = b.toLowerCase();

        int[] freq = new int[26];
        for (int i = 0; i < a.length(); i++) {
            freq[a.charAt(i) - 'a']++;
            freq[b.charAt(i) - 'a']--;
        }
        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

