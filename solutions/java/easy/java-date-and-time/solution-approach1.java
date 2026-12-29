// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-date-and-time/problem?isFullScreen=true
// Problem     Java Date and Time
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-29, 09:47 p.m.
// Technique   java-calendar-api-usage
// Time        O(1)
// Space       O(1)
// Insight     The implementation utilizes the Java Calendar API to map a specific date to its corresponding day of the week by adjusting the zero-indexed month field.
// Interview   Before: "How would you determine the day of the week for a given date without manual leap year calculations?" After: "I would use the Calendar class to set the date fields, which handles leap years and calendar logic in O(1) time complexity."
// Pitfalls    (1) Failing to subtract one from the month input, as the Calendar class uses zero-based indexing for months.  (2) Forgetting to set the locale to English, which may cause unexpected output formats in different system environments.
// ──────────────────────────────────────────────────



class Result {
    public static String findDay(int month, int day, int year) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.MONTH, month - 1);
        calendar.set(Calendar.DAY_OF_MONTH, day);

        return calendar.getDisplayName(
            Calendar.DAY_OF_WEEK,
            Calendar.LONG,
            Locale.ENGLISH
        ).toUpperCase(Locale.ENGLISH);

    }

}

