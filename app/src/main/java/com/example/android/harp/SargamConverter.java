package com.example.android.harp;

import java.util.Locale;

/**
 * Converts sargam notations to numeric harmonica notations.
 *
 * <p>Pure Java (no Android dependencies) so the conversion used by
 * {@link MainActivity} can be unit tested on the host JVM. Entries are
 * ordered longest-first: "SA2" must be replaced before "SA", otherwise
 * "SA2" incorrectly becomes "42" instead of "7".
 */
public final class SargamConverter {

    private static final String[][] NOTES = {
            {"SA2", "7"},
            {"DHA", "-6"},
            {"SA", "4"},
            {"RE", "-4"},
            {"GA", "5"},
            {"MA", "-5"},
            {"PA", "6"},
            {"NI", "-7"},
    };

    private SargamConverter() {
    }

    public static String convert(String input) {
        if (input == null) {
            return "";
        }
        String result = input.trim().toUpperCase(Locale.ROOT);
        if (result.isEmpty()) {
            return "";
        }
        for (String[] note : NOTES) {
            result = result.replace(note[0], note[1]);
        }
        return result;
    }
}
