package com.github.tomoorefr.api_catalog_pricing.domain.common;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PricingUtils {

    private static final BigDecimal ROUNDING_STEP = BigDecimal.valueOf(0.05);

    public static BigDecimal roundToNearestFiveCents(BigDecimal value) {
        if(value == null) throw new IllegalArgumentException("value cannot be null");
        return value.divide(ROUNDING_STEP, 0, RoundingMode.UP).multiply(ROUNDING_STEP);
    }

    private PricingUtils() {
        throw new IllegalStateException("Utility class");
    }

}
