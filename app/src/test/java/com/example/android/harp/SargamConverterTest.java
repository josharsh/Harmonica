package com.example.android.harp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Local unit tests for the basic input/conversion flow. These run on the
 * host JVM (no Android runtime needed) because {@link SargamConverter} is
 * pure Java.
 */
public class SargamConverterTest {

    @Test
    public void fullScale_convertsEachNote() {
        assertEquals("4 -4 5 -5 6 -6 -7 7",
                SargamConverter.convert("SA RE GA MA PA DHA NI SA2"));
    }

    @Test
    public void sa2_isNotConvertedAsSaPlusTwo() {
        // Regression test: the old code replaced SA first (and never
        // reached SA2), so "SA2" became "42".
        assertEquals("7", SargamConverter.convert("SA2"));
        assertEquals("4 7 4", SargamConverter.convert("SA SA2 SA"));
    }

    @Test
    public void lowercaseInput_converts() {
        assertEquals("4 -4 5", SargamConverter.convert("sa re ga"));
    }

    @Test
    public void mixedCaseAndExtraWhitespace_converts() {
        assertEquals("4   -4", SargamConverter.convert("  Sa   Re  "));
    }

    @Test
    public void emptyAndNullInput_returnEmpty() {
        assertEquals("", SargamConverter.convert(""));
        assertEquals("", SargamConverter.convert("   "));
        assertEquals("", SargamConverter.convert(null));
    }

    @Test
    public void unknownTokens_arePreservedUpperCased() {
        assertEquals("4 HELLO -4", SargamConverter.convert("SA HELLO RE"));
    }

    @Test
    public void noLeadingSpaceInOutput() {
        assertEquals("4", SargamConverter.convert("SA"));
    }
}
