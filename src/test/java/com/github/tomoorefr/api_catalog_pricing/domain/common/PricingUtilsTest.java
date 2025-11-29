package com.github.tomoorefr.api_catalog_pricing.domain.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PricingUtilsTest {

    @ParameterizedTest
    @CsvSource({
        "0.95, 0.95",   // Already multiple of 0.05
        "0.99, 1.00",   // Rounds up to 1.00
        "1.00, 1.00",   // Already multiple of 0.05
        "1.01, 1.05",   // Rounds up to 1.05
        "1.02, 1.05"    // Rounds up to 1.05
    })
    void testRoundToNearestFiveCents(String input, String expected) {
        var result = PricingUtils.roundToNearestFiveCents(new BigDecimal(input));
        assertEquals(new BigDecimal(expected), result);
    }

    @Test
    void testRoundToNearestFiveCents_nullValue() {
        assertThrows(IllegalArgumentException.class, () -> PricingUtils.roundToNearestFiveCents(null));
    }

}